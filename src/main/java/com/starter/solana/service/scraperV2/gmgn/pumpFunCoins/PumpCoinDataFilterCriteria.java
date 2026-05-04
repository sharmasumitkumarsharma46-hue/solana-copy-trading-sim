package com.starter.solana.service.scraperV2.gmgn.pumpFunCoins;

import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PumpCoinDataFilterCriteria implements FilterCriteria {
    // PairData filters
    private Double minQuoteReserve;
    private Double maxQuoteReserve;
    
    private Double minInitialLiquidity;
    private Double maxInitialLiquidity;
    
    private Long minOpenTimestamp;
    private Long maxOpenTimestamp;
    
    // BaseTokenInfo filters
    private Long minTotalSupply;
    private Long maxTotalSupply;
    
    private Double minPrice;
    private Double maxPrice;
    
    private Integer minHolderCount;
    private Integer maxHolderCount;
    
    private Double minPriceChangePercent1m;
    private Double maxPriceChangePercent1m;
    
    private Double minPriceChangePercent5m;
    private Double maxPriceChangePercent5m;
    
    private Double minPriceChangePercent1h;
    private Double maxPriceChangePercent1h;
    
    private Double minBurnRatio;
    private Double maxBurnRatio;
    
    private Double minLiquidity;
    private Double maxLiquidity;
    
    private Double minTop10HolderRate;
    private Double maxTop10HolderRate;
    
    private Double minMarketCap;
    private Double maxMarketCap;
    
    private Double minCreatorBalanceRate;
    private Double maxCreatorBalanceRate;
    
    private Double minRatTraderAmountRate;
    private Double maxRatTraderAmountRate;
    
    private Double minBluechipOwnerPercentage;
    private Double maxBluechipOwnerPercentage;
    
    private Integer minSmartDegenCount;
    private Integer maxSmartDegenCount;
    
    private Integer minRenownedCount;
    private Integer maxRenownedCount;
    
    private Double minVolume;
    private Double maxVolume;
    
    private Integer minSwaps;
    private Integer maxSwaps;
    
    private Integer minBuys;
    private Integer maxBuys;
    
    private Integer minSells;
    private Integer maxSells;
    
    // Status filters
    private Integer launchpadStatus;
    private Integer renouncedMint;
    private Integer renouncedFreezeAccount;
    
    // Boolean filters
    private Boolean isShowAlert;
    
    // String match filters
    private String poolTypeStr;
    private String quoteSymbol;
    private String burnStatus;
    private String creatorTokenStatus;
    
    // Social media presence filters
    private Boolean hasTwitter;
    private Boolean hasWebsite;
    private Boolean hasTelegram;
}