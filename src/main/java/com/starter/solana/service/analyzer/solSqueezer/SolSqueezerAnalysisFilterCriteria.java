package com.starter.solana.service.analyzer.solSqueezer;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SolSqueezerAnalysisFilterCriteria {
    private Double minSolBalance;
    private Double maxSolBalance;
    private Integer minTradesPeriodDays;
    private Integer maxTradesPeriodDays;
    private Integer minLastTradeHoursAgo;
    private Integer maxLastTradeHoursAgo;
    private Integer minMedianTradeDurationMinutes;
    private Integer maxMedianTradeDurationMinutes;
    private Double minAvgTradesPerDay;
    private Double maxAvgTradesPerDay;
    private Double minAvgBuySizeSol;
    private Double maxAvgBuySizeSol;
    private Double minMedianFirstBuyMcap;
    private Double maxMedianFirstBuyMcap;
    private Double minRoiPercentage;
    private Double maxRoiPercentage;
    private Double minPnlSol;
    private Double maxPnlSol;
    private Double minWinRatePercentage;
    private Double maxWinRatePercentage;
    private Integer minWinStreak;
    private Integer maxWinStreak;
    private Integer minTotalTrades;
    private Integer maxTotalTrades;
    private Double minFastTradesPercentage;
    private Double maxFastTradesPercentage;
    private Integer minTotalTransactions;
    private Integer maxTotalTransactions;
}