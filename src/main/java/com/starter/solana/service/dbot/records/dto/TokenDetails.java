package com.starter.solana.service.dbot.records.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TokenDetails {
    private String contract;
    private Long createAt;
    private String name;
    private String symbol;
    private int decimals;
    private String totalSupply;
    private String icon;
    private String freezeAuthority;
    private String mintAuthority;
    private String tokenProgram;
}