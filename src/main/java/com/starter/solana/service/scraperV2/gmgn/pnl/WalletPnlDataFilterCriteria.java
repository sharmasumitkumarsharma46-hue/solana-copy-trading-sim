package com.starter.solana.service.scraperV2.gmgn.pnl;

import com.starter.solana.service.scraperV2.strategy.FilterCriteria;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WalletPnlDataFilterCriteria implements FilterCriteria {
    // Social media filters
    private Boolean twitterBind;
    private Integer minTwitterFansNum;
    private Integer maxTwitterFansNum;
    private String twitterUsername;
    private String twitterName;
    private String ens;

    // Balance filters
    private Double minEthBalance;
    private Double maxEthBalance;

    private Double minSolBalance;
    private Double maxSolBalance;

    private Double minTrxBalance;
    private Double maxTrxBalance;

    private Double minTotalValue;
    private Double maxTotalValue;

    // Profit and PNL filters
    private Double minUnrealizedProfit;
    private Double maxUnrealizedProfit;

    private Double minUnrealizedPnl;
    private Double maxUnrealizedPnl;

    private Double minRealizedProfit;
    private Double maxRealizedProfit;

    private Double minPnl;
    private Double maxPnl;

    private Double minPnl7d;
    private Double maxPnl7d;

    private Double minPnl30d;
    private Double maxPnl30d;

    private Double minRealizedProfit7d;
    private Double maxRealizedProfit7d;

    private Double minRealizedProfit30d;
    private Double maxRealizedProfit30d;

    private Double minWinrate;
    private Double maxWinrate;

    private Double minAllPnl;
    private Double maxAllPnl;

    private Double minTotalProfit;
    private Double maxTotalProfit;

    private Double minTotalProfitPnl;
    private Double maxTotalProfitPnl;

    // Transaction count filters
    private Integer minBuy30d;
    private Integer maxBuy30d;

    private Integer minSell30d;
    private Integer maxSell30d;

    private Integer minBuy7d;
    private Integer maxBuy7d;

    private Integer minSell7d;
    private Integer maxSell7d;

    private Integer minBuy;
    private Integer maxBuy;

    private Integer minSell;
    private Integer maxSell;

    // Cost and profit metrics
    private Double minHistoryBoughtCost;
    private Double maxHistoryBoughtCost;

    private Double minTokenAvgCost;
    private Double maxTokenAvgCost;

    private Double minTokenSoldAvgProfit;
    private Double maxTokenSoldAvgProfit;

    private Integer minTokenNum;
    private Integer maxTokenNum;

    private Integer minProfitNum;
    private Integer maxProfitNum;

    // PNL distribution filters
    private Integer minPnlLtMinusDot5Num;
    private Integer maxPnlLtMinusDot5Num;

    private Integer minPnlMinusDot50xNum;
    private Integer maxPnlMinusDot50xNum;

    private Integer minPnlLt2xNum;
    private Integer maxPnlLt2xNum;

    private Integer minPnl2x5xNum;
    private Integer maxPnl2x5xNum;

    private Integer minPnlGt5xNum;
    private Integer maxPnlGt5xNum;

    // Time and activity filters
    private Long minLastActiveTimestamp;
    private Long maxLastActiveTimestamp;

    private Integer minFollowersCount;
    private Integer maxFollowersCount;

    private Boolean isContract;

    private Long minUpdatedAt;
    private Long maxUpdatedAt;

    private Double minAvgHoldingPeriod;
    private Double maxAvgHoldingPeriod;
}