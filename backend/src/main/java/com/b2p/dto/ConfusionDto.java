package com.b2p.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ConfusionDto {
    private String reason;
    private WrongCompanyDto wrongCompany;
    private String brandName;
    private String wrongCompanyName;
}
