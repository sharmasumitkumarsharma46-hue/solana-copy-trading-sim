package com.starter.solana.service.scraper.gmgn.topTraders;

import com.starter.solana.service.scraper.FilterCriteria;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TopTradersFilterCriteria implements FilterCriteria {
    private Double minBalance;
    private Double maxBalance;
    private Double minBought;
    private Double maxBought;
    private Double minSold;
    private Double maxSold;
    private Double minPnl;
    private Double maxPnl;
    private Double minPnlPercent;
    private Double maxPnlPercent;
    private Double minRealized;
    private Double maxRealized;
    private Double minRealizedPercent;
    private Double maxRealizedPercent;
    private Double minUnrealized;
    private Double maxUnrealized;
    private Double minAverageCost;
    private Double maxAverageCost;
    private Double minAverageSold;
    private Double maxAverageSold;
    private Integer minBoughtTxnCount;
    private Integer maxBoughtTxnCount;
    private Integer minSoldTxnCount;
    private Integer maxSoldTxnCount;
    private Integer minTimeAgo;
    private Integer maxTimeAgo;
}