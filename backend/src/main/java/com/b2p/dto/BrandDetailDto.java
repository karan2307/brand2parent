package com.b2p.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class BrandDetailDto {
    private String type;
    private BrandDto brand;
    private List<OwnershipDto> owners;
    private CompanyDto investableCompany;
    private boolean investmentAvailable;
    private List<ConfusionDto> confusions;
    private OwnershipGraphDto graph;
}
