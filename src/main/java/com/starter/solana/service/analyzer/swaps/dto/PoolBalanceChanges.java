package com.starter.solana.service.analyzer.swaps.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class PoolBalanceChanges {
    private BigDecimal preSol;
    private BigDecimal postSol;
    private BigDecimal solChange;
    private BigDecimal preToken;
    private BigDecimal postToken;
    private BigDecimal tokenChange;
    private Integer tokenDecimals;
}