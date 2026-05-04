package com.starter.solana.service.scraper.gmgn.pumpCoin;

import com.starter.solana.service.scraper.FilterCriteria;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PumpCoinFilterCriteria implements FilterCriteria {
    private Integer minRank;
    private Integer maxRank;
    private Double minVolume;
    private Double maxVolume;
    private Double minBuyVolume;
    private Double maxBuyVolume;
    private Integer minBuyTransactions;
    private Integer maxBuyTransactions;
    private Double minSellVolume;
    private Double maxSellVolume;
    private Integer minSellTransactions;
    private Integer maxSellTransactions;
    private Double minVolumeIncrease;
    private Double maxVolumeIncrease;
    private Double minPrice;
    private Double maxPrice;
    private Double minPriceIncrease;
    private Double maxPriceIncrease;
}