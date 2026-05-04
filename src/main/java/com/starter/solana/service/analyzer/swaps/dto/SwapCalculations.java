package com.starter.solana.service.analyzer.swaps.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class SwapCalculations {
    private BigDecimal priceImpact;
    private BigDecimal liquidityPoolValueUsd;
    private BigDecimal marketCapUsd;
    private BigDecimal swapValueUsd;
}