package com.b2p.mapper;

import com.b2p.dto.*;
import com.b2p.entity.Brand;
import com.b2p.entity.Company;
import com.b2p.entity.Confusion;
import com.b2p.entity.Ownership;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface EntityMapper {

    default CompanyDto toCompanyDto(Company company) {
        if (company == null) return null;
        return CompanyDto.builder()
                .id(company.getId())
                .name(company.getName())
                .slug(company.getSlug())
                .isPublic(company.isPublic())
                .ticker(company.getTicker())
                .exchange(company.getExchange())
                .country(company.getCountry())
                .sector(company.getSector())
                .description(company.getDescription())
                .website(company.getWebsite())
                .build();
    }

    @Mapping(target = "aliases", source = "aliases", qualifiedByName = "aliasesToList")
    BrandDto toBrandDto(Brand brand);

    @Mapping(target = "company", source = "company")
    OwnershipDto toOwnershipDto(Ownership ownership);

    @Mapping(target = "wrongCompany", source = "wrongCompany", qualifiedByName = "toWrongCompany")
    @Mapping(target = "brandName", ignore = true)
    @Mapping(target = "wrongCompanyName", ignore = true)
    ConfusionDto toConfusionDto(Confusion confusion);

    @Mapping(target = "aliases", source = "aliases", qualifiedByName = "aliasesToList")
    @Mapping(target = "relationship", ignore = true)
    @Mapping(target = "notes", ignore = true)
    BrandSummaryDto toBrandSummaryDto(Brand brand);

    @Named("aliasesToList")
    default List<String> aliasesToList(String aliases) {
        if (aliases == null || aliases.isBlank()) {
            return Collections.emptyList();
        }
        return Arrays.stream(aliases.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }

    @Named("toWrongCompany")
    default WrongCompanyDto toWrongCompany(Company company) {
        if (company == null) {
            return null;
        }
        return WrongCompanyDto.builder()
                .name(company.getName())
                .ticker(company.getTicker())
                .exchange(company.getExchange())
                .build();
    }
}
