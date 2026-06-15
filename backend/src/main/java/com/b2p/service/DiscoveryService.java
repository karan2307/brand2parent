package com.b2p.service;

import com.b2p.dto.*;
import com.b2p.entity.Brand;
import com.b2p.entity.Company;
import com.b2p.entity.Confusion;
import com.b2p.entity.Ownership;
import com.b2p.exception.ResourceNotFoundException;
import com.b2p.mapper.EntityMapper;
import com.b2p.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DiscoveryService {

    private final BrandRepository brandRepository;
    private final CompanyRepository companyRepository;
    private final OwnershipRepository ownershipRepository;
    private final ConfusionRepository confusionRepository;
    private final EntityMapper mapper;

    public SearchResponseDto search(String query) {
        String q = query == null ? "" : query.trim();
        if (q.isEmpty()) {
            return SearchResponseDto.builder().results(List.of()).query(q).build();
        }

        List<SearchResultDto> results = new ArrayList<>();

        brandRepository.search(q).stream()
                .sorted(Comparator.comparing(b -> relevanceScore(b.getName(), q)))
                .limit(20).forEach(brand -> {
            Ownership ownership = ownershipRepository.findByBrandId(brand.getId()).stream().findFirst().orElse(null);
            Company owner = ownership != null ? ownership.getCompany() : null;
            results.add(SearchResultDto.builder()
                    .type("brand")
                    .id(brand.getId())
                    .slug(brand.getSlug())
                    .name(brand.getName())
                    .category(brand.getCategory())
                    .ownerName(owner != null ? owner.getName() : null)
                    .isPublic(owner != null && owner.isPublic())
                    .ticker(owner != null ? owner.getTicker() : null)
                    .exchange(owner != null ? owner.getExchange() : null)
                    .build());
        });

        companyRepository.search(q).stream()
                .sorted(Comparator.comparing(c -> relevanceScore(c.getName(), q)))
                .limit(20).forEach(company ->
                results.add(SearchResultDto.builder()
                        .type("company")
                        .id(company.getId())
                        .slug(company.getSlug())
                        .name(company.getName())
                        .isPublic(company.isPublic())
                        .ticker(company.getTicker())
                        .exchange(company.getExchange())
                        .sector(company.getSector())
                        .build()));

        Set<String> seen = new HashSet<>();
        List<SearchResultDto> deduped = results.stream()
                .filter(r -> seen.add(r.getType() + "-" + r.getSlug()))
                .limit(25)
                .collect(Collectors.toList());

        return SearchResponseDto.builder().results(deduped).query(q).build();
    }

    public BrandDetailDto getBrandBySlug(String slug) {
        Brand brand = brandRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Brand not found"));

        List<Ownership> ownerships = ownershipRepository.findByBrandId(brand.getId());
        List<OwnershipDto> owners = ownerships.stream()
                .map(mapper::toOwnershipDto)
                .collect(Collectors.toList());

        List<ConfusionDto> confusions = confusionRepository.findByBrandId(brand.getId()).stream()
                .map(mapper::toConfusionDto)
                .collect(Collectors.toList());

        CompanyDto investable = owners.stream()
                .map(OwnershipDto::getCompany)
                .filter(c -> c != null && c.isPublic())
                .findFirst()
                .orElse(null);

        return BrandDetailDto.builder()
                .type("brand")
                .brand(mapper.toBrandDto(brand))
                .owners(owners)
                .investableCompany(investable)
                .investmentAvailable(investable != null)
                .confusions(confusions)
                .graph(buildOwnershipGraph(brand, ownerships))
                .build();
    }

    public CompanyDetailDto getCompanyBySlug(String slug) {
        Company company = companyRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found"));

        List<BrandSummaryDto> brands = ownershipRepository.findByCompanyId(company.getId()).stream()
                .map(o -> {
                    BrandSummaryDto dto = mapper.toBrandSummaryDto(o.getBrand());
                    dto.setRelationship(o.getRelationship());
                    dto.setNotes(o.getNotes());
                    return dto;
                })
                .sorted(Comparator.comparing(BrandSummaryDto::getName))
                .collect(Collectors.toList());

        List<ConfusionDto> confusions = confusionRepository.findByCompanyIdOrWrongCompanyId(company.getId()).stream()
                .map(c -> {
                    ConfusionDto dto = mapper.toConfusionDto(c);
                    if (c.getBrand() != null) {
                        dto.setBrandName(c.getBrand().getName());
                    }
                    if (c.getWrongCompany() != null) {
                        dto.setWrongCompanyName(c.getWrongCompany().getName());
                    }
                    return dto;
                })
                .collect(Collectors.toList());

        return CompanyDetailDto.builder()
                .type("company")
                .company(mapper.toCompanyDto(company))
                .brands(brands)
                .investmentAvailable(company.isPublic())
                .confusions(confusions)
                .build();
    }

    public List<BrandDetailDto> getFeatured() {
        List<String> slugs = List.of("melody", "instagram", "amul", "iphone", "maggi", "parle-g");
        return slugs.stream()
                .map(slug -> {
                    try {
                        return getBrandBySlug(slug);
                    } catch (ResourceNotFoundException e) {
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    public StatsDto getStats() {
        long companies = companyRepository.count();
        return StatsDto.builder()
                .brands(brandRepository.count())
                .companies(companies)
                .publicCompanies(companyRepository.countByIsPublicTrue())
                .privateCompanies(companyRepository.countByIsPublicFalse())
                .build();
    }

    private OwnershipGraphDto buildOwnershipGraph(Brand brand, List<Ownership> ownerships) {
        List<GraphNodeDto> nodes = new ArrayList<>();
        List<GraphEdgeDto> edges = new ArrayList<>();

        String brandNodeId = "brand-" + brand.getId();
        nodes.add(GraphNodeDto.builder()
                .id(brandNodeId)
                .label(brand.getName())
                .nodeType("brand")
                .isPublic(false)
                .slug(brand.getSlug())
                .build());

        int edgeIdx = 0;
        for (Ownership o : ownerships) {
            Company c = o.getCompany();
            String companyNodeId = "company-" + c.getId();
            if (nodes.stream().noneMatch(n -> n.getId().equals(companyNodeId))) {
                nodes.add(GraphNodeDto.builder()
                        .id(companyNodeId)
                        .label(c.getName())
                        .nodeType("company")
                        .isPublic(c.isPublic())
                        .ticker(c.getTicker())
                        .slug(c.getSlug())
                        .build());
            }
            edges.add(GraphEdgeDto.builder()
                    .id("edge-" + edgeIdx++)
                    .source(brandNodeId)
                    .target(companyNodeId)
                    .label(o.getRelationship())
                    .build());
        }

        for (Confusion confusion : confusionRepository.findByBrandId(brand.getId())) {
            if (confusion.getWrongCompany() != null) {
                Company wc = confusion.getWrongCompany();
                String wrongNodeId = "company-" + wc.getId();
                if (nodes.stream().noneMatch(n -> n.getId().equals(wrongNodeId))) {
                    nodes.add(GraphNodeDto.builder()
                            .id(wrongNodeId)
                            .label(wc.getName())
                            .nodeType("wrong-company")
                            .isPublic(wc.isPublic())
                            .ticker(wc.getTicker())
                            .slug(wc.getSlug())
                            .build());
                }
                edges.add(GraphEdgeDto.builder()
                        .id("edge-" + edgeIdx++)
                        .source(brandNodeId)
                        .target(wrongNodeId)
                        .label("commonly confused with")
                        .build());
            }
        }

        return OwnershipGraphDto.builder().nodes(nodes).edges(edges).build();
    }

    private static int relevanceScore(String name, String query) {
        String n = name.toLowerCase();
        String q = query.toLowerCase();
        if (n.equals(q)) return 0;
        if (n.startsWith(q)) return 1;
        return 2;
    }
}
