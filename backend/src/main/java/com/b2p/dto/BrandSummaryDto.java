package com.b2p.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class BrandSummaryDto {
    private Long id;
    private String name;
    private String slug;
    private String category;
    private String description;
    private List<String> aliases;
    private String relationship;
    private String notes;
}
