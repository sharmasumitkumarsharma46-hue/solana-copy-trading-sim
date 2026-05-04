package com.starter.solana.service.analyzer.gmgn;

import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SmartMoneyAnalysisFilterCriteria implements FilterCriteria {
    private Double minPnl7d;
    private Double maxPnl7d;
    private Double minRealizedProfit7d;
    private Double maxRealizedProfit7d;
    private Double minWinrate7d;
    private Double maxWinrate7d;
    private Double minUnrealizedProfits;
    private Double maxUnrealizedProfits;
    private Double minTotalProfit;
    private Double maxTotalProfit;
    private Integer minBuys7d;
    private Integer maxBuys7d;
    private Integer minSells7d;
    private Integer maxSells7d;
    private Double minAvgBuySum;
    private Double maxAvgBuySum;
    private Double minSolBalance;
    private Double maxSolBalance;
    private Integer minUniqueTokens;
    private Integer maxUniqueTokens;
}