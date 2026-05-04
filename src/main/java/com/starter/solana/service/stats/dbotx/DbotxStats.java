package com.starter.solana.service.stats.dbotx;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DbotxStats {
    private String myWalletAddress;
    private String targetWalletAddress;

    // Basic metrics
    private BigDecimal count;
    private BigDecimal totalVolume;
    private BigDecimal roi;
    private BigDecimal roiWithoutFees;
    private BigDecimal pnl;
    private BigDecimal pnlWithoutFees;

    // Price differences
    private BigDecimal averagePriceDifferent;
    private BigDecimal maxPriceDifferent;
    private BigDecimal minPriceDifferent;
    private BigDecimal buyAveragePriceDifferent;
    private BigDecimal sellAveragePriceDifferent;
    private BigDecimal weightedAveragePriceDifferent;

    // Costs
    private BigDecimal gasFeesCost;
    private BigDecimal platformFeesCost;

    // Failed transactions
    private BigDecimal failedCount;

    // Block
    private BigDecimal averageBlockDifference;
    private BigDecimal maxBlockDifference;
    private BigDecimal minBlockDifference;
    private BigDecimal buyAverageBlockDifference;
    private BigDecimal sellAverageBlockDifference;
}