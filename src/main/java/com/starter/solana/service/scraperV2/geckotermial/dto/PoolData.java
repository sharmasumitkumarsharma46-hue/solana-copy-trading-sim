package com.starter.solana.service.scraperV2.geckotermial.dto;

import com.starter.solana.service.scraperV2.TokenAddress;
import com.starter.solana.service.scraperV2.strategy.ScrapedData;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class PoolData implements ScrapedData, TokenAddress {
    private String id;
    private String type;
    private PoolAttributes attributes;
    private Relationships relationships;
    private String tokenAddress;

    @Override
    public String getAddress() {
        return tokenAddress;
    }
}