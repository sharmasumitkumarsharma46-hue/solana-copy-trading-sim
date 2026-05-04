package com.starter.solana.service.scraperV2.gmgn.trendingCoins.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrendingCoinResponse {
    private int code;
    private String msg;
    private TrendingCoinData data;
}