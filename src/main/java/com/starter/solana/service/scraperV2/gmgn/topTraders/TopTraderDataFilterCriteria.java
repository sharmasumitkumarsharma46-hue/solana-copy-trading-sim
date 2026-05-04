package com.starter.solana.service.scraperV2.gmgn.topTraders;

import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import lombok.Builder;
import lombok.Data;

import java.math.BigInteger;

@Data
@Builder
public class TopTraderDataFilterCriteria implements FilterCriteria {
    private Double minAmountCur;
    private Double maxAmountCur;
    
    private Double minUsdValue;
    private Double maxUsdValue;
    
    private Double minCostCur;
    private Double maxCostCur;
    
    private Double minSellAmountCur;
    private Double maxSellAmountCur;
    
    private Double minSellAmountPercentage;
    private Double maxSellAmountPercentage;
    
    private Double minSellVolumeCur;
    private Double maxSellVolumeCur;
    
    private Double minBuyVolumeCur;
    private Double maxBuyVolumeCur;
    
    private Double minBuyAmountCur;
    private Double maxBuyAmountCur;
    
    private Double minNetflowUsd;
    private Double maxNetflowUsd;
    
    private Double minNetflowAmount;
    private Double maxNetflowAmount;
    
    private Integer minBuyTxCountCur;
    private Integer maxBuyTxCountCur;
    
    private Integer minSellTxCountCur;
    private Integer maxSellTxCountCur;
    
    private BigInteger minBalance;
    private BigInteger maxBalance;
    
    private Double minProfit;
    private Double maxProfit;
    
    private Double minRealizedProfit;
    private Double maxRealizedProfit;
    
    private Double minProfitChange;
    private Double maxProfitChange;
    
    private Double minAmountPercentage;
    private Double maxAmountPercentage;
    
    private Double minUnrealizedProfit;
    private Double maxUnrealizedProfit;
    
    private Double minAvgCost;
    private Double maxAvgCost;
    
    private Double minAvgSold;
    private Double maxAvgSold;
    
    private Double minAccuAmount;
    private Double maxAccuAmount;
    
    private Double minAccuCost;
    private Double maxAccuCost;
    
    private Double minCost;
    private Double maxCost;
    
    private Double minTotalCost;
    private Double maxTotalCost;
    
    private Long minLastActiveTimestamp;
    private Long maxLastActiveTimestamp;
    
    private Long minCreatedAt;
    private Long maxCreatedAt;
}