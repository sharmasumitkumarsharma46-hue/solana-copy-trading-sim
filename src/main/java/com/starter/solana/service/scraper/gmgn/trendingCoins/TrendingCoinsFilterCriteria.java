package com.starter.solana.service.scraper.gmgn.trendingCoins;

import com.starter.solana.service.scraper.FilterCriteria;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TrendingCoinsFilterCriteria implements FilterCriteria {
    private Integer minAgeInMinutes;
    private Integer maxAgeInMinutes;
    private Double minLiquidity;
    private Double maxLiquidity;
    private Double minMcap;
    private Double maxMcap;
    private Double minHolders;
    private Double maxHolders;
    private Integer minTransactions;
    private Integer maxTransactions;
    private Integer minBuyTransactions;
    private Integer maxBuyTransactions;
    private Integer minSellTransactions;
    private Integer maxSellTransactions;
    private Double minVolume;
    private Double maxVolume;
    private Double minPrice;
    private Double maxPrice;
    private Boolean noMint;
    private Boolean blacklist;
    private Boolean burnt;
    private Double minTop10;
    private Double maxTop10;
    private Double minInsiders;
    private Double maxInsiders;
}