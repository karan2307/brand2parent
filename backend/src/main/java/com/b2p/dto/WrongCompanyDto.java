package com.b2p.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WrongCompanyDto {
    private String name;
    private String ticker;
    private String exchange;
}
