package com.b2p.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OwnershipGraphDto {
    private List<GraphNodeDto> nodes;
    private List<GraphEdgeDto> edges;
}
