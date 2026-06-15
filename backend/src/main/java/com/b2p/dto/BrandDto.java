package com.b2p.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class BrandDto {
    private Long id;
    private String name;
    private String slug;
    private String category;
    private String description;
    private List<String> aliases;
}
