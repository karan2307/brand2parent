package com.b2p.controller;

import com.b2p.dto.*;
import com.b2p.service.DiscoveryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Discovery")
public class DiscoveryController {

    private final DiscoveryService discoveryService;

    @GetMapping("/health")
    @Operation(summary = "Health check")
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }

    @GetMapping("/search")
    @Operation(summary = "Search brands and companies")
    public SearchResponseDto search(@RequestParam(required = false, defaultValue = "") String q) {
        return discoveryService.search(q);
    }

    @GetMapping("/brands/{slug}")
    @Operation(summary = "Get brand details with ownership graph")
    public BrandDetailDto getBrand(@PathVariable String slug) {
        return discoveryService.getBrandBySlug(slug);
    }

    @GetMapping("/companies/{slug}")
    @Operation(summary = "Get company details")
    public CompanyDetailDto getCompany(@PathVariable String slug) {
        return discoveryService.getCompanyBySlug(slug);
    }

    @GetMapping("/featured")
    @Operation(summary = "Get featured brand examples")
    public Map<String, List<BrandDetailDto>> featured() {
        return Map.of("featured", discoveryService.getFeatured());
    }

    @GetMapping("/stats")
    @Operation(summary = "Get database statistics")
    public StatsDto stats() {
        return discoveryService.getStats();
    }
}
