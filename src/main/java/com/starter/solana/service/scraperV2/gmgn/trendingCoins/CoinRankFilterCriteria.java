package com.starter.solana.service.scraperV2.gmgn.trendingCoins;

import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CoinRankFilterCriteria implements FilterCriteria {
    // Price filters
    private Double minPrice;
    private Double maxPrice;
    
    private Double minPriceChangePercent;
    private Double maxPriceChangePercent;
    
    private Double minPriceChangePercent1m;
    private Double maxPriceChangePercent1m;
    
    private Double minPriceChangePercent5m;
    private Double maxPriceChangePercent5m;
    
    private Double minPriceChangePercent1h;
    private Double maxPriceChangePercent1h;
    
    // Volume and liquidity filters
    private Integer minSwaps;
    private Integer maxSwaps;
    
    private Double minVolume;
    private Double maxVolume;
    
    private Double minLiquidity;
    private Double maxLiquidity;
    
    private Double minMarketCap;
    private Double maxMarketCap;
    
    private Double minInitialLiquidity;
    private Double maxInitialLiquidity;
    
    // Holder related filters
    private Integer minHolderCount;
    private Integer maxHolderCount;
    
    private Double minTop10HolderRate;
    private Double maxTop10HolderRate;
    
    // Transaction filters
    private Integer minBuys;
    private Integer maxBuys;
    
    private Integer minSells;
    private Integer maxSells;
    
    // Trader metrics
    private Double minRatTraderAmountRate;
    private Double maxRatTraderAmountRate;
    
    private Double minBluechipOwnerPercentage;
    private Double maxBluechipOwnerPercentage;
    
    private Integer minSmartDegenCount;
    private Integer maxSmartDegenCount;
    
    private Integer minRenownedCount;
    private Integer maxRenownedCount;
    
    // Timestamp filters
    private Long minPoolCreationTimestamp;
    private Long maxPoolCreationTimestamp;
    
    private Long minOpenTimestamp;
    private Long maxOpenTimestamp;
    
    // Level filters
    private Integer minHotLevel;
    private Integer maxHotLevel;
    
    // Status filters
    private Integer launchpadStatus;
    private Integer renouncedMint;
    private Integer renouncedFreezeAccount;
    private Integer dexscrAd;
    private Integer dexscrUpdateLink;
    private Integer ctoFlag;
    private Integer twitterChangeFlag;
    
    // Boolean filters
    private Boolean isShowAlert;
    private Boolean creatorClose;
    
    // String match filters
    private String chain;
    private String burnStatus;
    private String creatorTokenStatus;
    
    // Social media presence filters
    private Boolean hasTwitter;
    private Boolean hasWebsite;
    private Boolean hasTelegram;
}