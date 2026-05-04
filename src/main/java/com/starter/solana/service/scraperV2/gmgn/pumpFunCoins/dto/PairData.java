package com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.dto;

import com.starter.solana.service.scraperV2.TokenAddress;
import com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.dto.BaseTokenInfo;
import com.starter.solana.service.scraperV2.strategy.ScrapedData;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PairData implements ScrapedData, TokenAddress {
    private Long id;

    @JsonProperty("address")
    private String poolAddress;
    
    @JsonProperty("base_address")
    private String address;
    
    @JsonProperty("quote_address")
    private String quoteAddress;
    
    @JsonProperty("quote_reserve")
    private String quoteReserve;
    
    @JsonProperty("initial_liquidity")
    private String initialLiquidity;
    
    @JsonProperty("initial_quote_reserve")
    private String initialQuoteReserve;
    
    private String creator;
    
    @JsonProperty("pool_type_str")
    private String poolTypeStr;
    
    @JsonProperty("pool_type")
    private int poolType;
    
    @JsonProperty("quote_symbol")
    private String quoteSymbol;
    
    @JsonProperty("base_token_info")
    private BaseTokenInfo baseTokenInfo;
    
    @JsonProperty("open_timestamp")
    private Long openTimestamp;
    
    private String launchpad;

    @Override
    public String getAddress() {
        return address;
    }
}