package com.b2p.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GraphNodeDto {
    private String id;
    private String label;
    private String nodeType;
    @JsonProperty("isPublic")
    private boolean isPublic;
    private String ticker;
    private String slug;
}
