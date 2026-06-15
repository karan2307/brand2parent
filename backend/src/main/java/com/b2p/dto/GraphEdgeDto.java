package com.b2p.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GraphEdgeDto {
    private String id;
    private String source;
    private String target;
    private String label;
}
