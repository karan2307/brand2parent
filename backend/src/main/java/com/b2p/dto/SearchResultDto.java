package com.b2p.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SearchResultDto {
    private String type;
    private Long id;
    private String slug;
    private String name;
    private String category;
    private String ownerName;
    @JsonProperty("isPublic")
    private boolean isPublic;
    private String ticker;
    private String exchange;
    private String sector;
}
