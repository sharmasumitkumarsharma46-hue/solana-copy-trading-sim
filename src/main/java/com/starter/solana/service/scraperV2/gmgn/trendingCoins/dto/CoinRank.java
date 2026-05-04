package com.starter.solana.service.scraperV2.gmgn.trendingCoins.dto;

import com.starter.solana.service.scraperV2.TokenAddress;
import com.starter.solana.service.scraperV2.strategy.ScrapedData;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class CoinRank implements ScrapedData, TokenAddress {
    private Long id;
    private String chain;
    private String address;
    private String symbol;
    private String logo;
    private Double price;
    
    @JsonProperty("price_change_percent")
    private Double priceChangePercent;
    
    private Integer swaps;
    private Double volume;
    private Double liquidity;
    
    @JsonProperty("market_cap")
    private Double marketCap;
    
    @JsonProperty("hot_level")
    private Integer hotLevel;
    
    @JsonProperty("pool_creation_timestamp")
    private Long poolCreationTimestamp;
    
    @JsonProperty("holder_count")
    private Integer holderCount;
    
    @JsonProperty("twitter_username")
    private String twitterUsername;
    
    private String website;
    private String telegram;
    
    @JsonProperty("open_timestamp")
    private Long openTimestamp;
    
    @JsonProperty("price_change_percent1m")
    private Double priceChangePercent1m;
    
    @JsonProperty("price_change_percent5m")
    private Double priceChangePercent5m;
    
    @JsonProperty("price_change_percent1h")
    private Double priceChangePercent1h;
    
    private Integer buys;
    private Integer sells;
    
    @JsonProperty("initial_liquidity")
    private Double initialLiquidity;
    
    @JsonProperty("is_show_alert")
    private Boolean isShowAlert;
    
    @JsonProperty("top_10_holder_rate")
    private Double top10HolderRate;
    
    @JsonProperty("renounced_mint")
    private Integer renouncedMint;
    
    @JsonProperty("renounced_freeze_account")
    private Integer renouncedFreezeAccount;
    
    @JsonProperty("burn_ratio")
    private String burnRatio;
    
    @JsonProperty("burn_status")
    private String burnStatus;
    
    private String launchpad;
    
    @JsonProperty("dev_token_burn_amount")
    private String devTokenBurnAmount;
    
    @JsonProperty("dev_token_burn_ratio")
    private String devTokenBurnRatio;
    
    @JsonProperty("dexscr_ad")
    private Integer dexscrAd;
    
    @JsonProperty("dexscr_update_link")
    private Integer dexscrUpdateLink;
    
    @JsonProperty("cto_flag")
    private Integer ctoFlag;
    
    @JsonProperty("twitter_change_flag")
    private Integer twitterChangeFlag;
    
    @JsonProperty("creator_token_status")
    private String creatorTokenStatus;
    
    @JsonProperty("creator_close")
    private Boolean creatorClose;
    
    @JsonProperty("launchpad_status")
    private Integer launchpadStatus;
    
    @JsonProperty("rat_trader_amount_rate")
    private Double ratTraderAmountRate;
    
    @JsonProperty("bluechip_owner_percentage")
    private Double bluechipOwnerPercentage;
    
    @JsonProperty("smart_degen_count")
    private Integer smartDegenCount;
    
    @JsonProperty("renowned_count")
    private Integer renownedCount;
}