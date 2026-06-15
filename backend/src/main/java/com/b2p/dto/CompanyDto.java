package com.b2p.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CompanyDto {
    private Long id;
    private String name;
    private String slug;
    @JsonProperty("isPublic")
    private boolean isPublic;
    private String ticker;
    private String exchange;
    private String country;
    private String sector;
    private String description;
    private String website;
}
