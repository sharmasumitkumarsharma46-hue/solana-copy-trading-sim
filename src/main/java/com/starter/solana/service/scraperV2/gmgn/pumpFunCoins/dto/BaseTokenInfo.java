package com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.dto;

import com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.dto.SocialLinks;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class BaseTokenInfo {
    private String symbol;
    private String name;
    private String logo;
    
    @JsonProperty("total_supply")
    private Long totalSupply;
    
    private String price;
    
    @JsonProperty("holder_count")
    private Integer holderCount;
    
    @JsonProperty("launchpad_status")
    private Integer launchpadStatus;
    
    @JsonProperty("price_change_percent1m")
    private String priceChangePercent1m;
    
    @JsonProperty("price_change_percent5m")
    private String priceChangePercent5m;
    
    @JsonProperty("price_change_percent1h")
    private String priceChangePercent1h;
    
    @JsonProperty("burn_ratio")
    private String burnRatio;
    
    @JsonProperty("burn_status")
    private String burnStatus;
    
    @JsonProperty("is_show_alert")
    private Boolean isShowAlert;
    
    @JsonProperty("hot_level")
    private Integer hotLevel;
    
    private String liquidity;
    
    @JsonProperty("top_10_holder_rate")
    private Double top10HolderRate;
    
    @JsonProperty("renounced_mint")
    private Integer renouncedMint;
    
    @JsonProperty("renounced_freeze_account")
    private Integer renouncedFreezeAccount;
    
    @JsonProperty("social_links")
    private SocialLinks socialLinks;
    
    @JsonProperty("market_cap")
    private String marketCap;
    
    @JsonProperty("creator_balance_rate")
    private String creatorBalanceRate;
    
    @JsonProperty("creator_token_status")
    private String creatorTokenStatus;
    
    @JsonProperty("rat_trader_amount_rate")
    private String ratTraderAmountRate;
    
    @JsonProperty("bluechip_owner_percentage")
    private Double bluechipOwnerPercentage;
    
    @JsonProperty("smart_degen_count")
    private Integer smartDegenCount;
    
    @JsonProperty("renowned_count")
    private Integer renownedCount;
    
    private String volume;
    private Integer swaps;
    private Integer buys;
    private Integer sells;
    private String address;
}