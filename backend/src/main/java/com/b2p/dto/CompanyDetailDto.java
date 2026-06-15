package com.b2p.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class CompanyDetailDto {
    private String type;
    private CompanyDto company;
    private List<BrandSummaryDto> brands;
    private boolean investmentAvailable;
    private List<ConfusionDto> confusions;
}
