package com.b2p.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OwnershipDto {
    private String relationship;
    private String notes;
    private CompanyDto company;
}
