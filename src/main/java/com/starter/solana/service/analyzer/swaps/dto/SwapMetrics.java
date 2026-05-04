package com.starter.solana.service.analyzer.swaps.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SwapMetrics {
    private String txHash;
    private Long blockNumber;
    private Long timeStamp;
    private String ticket;
    private boolean isBuy;
    private double swapDollarValue;
    private double txTip;
    private double txFee;
    private double summaryFee;
    private double priceImpactPercentage;
    private double liquidityDollarValue;
    private double marketCapDollarValue;
}
