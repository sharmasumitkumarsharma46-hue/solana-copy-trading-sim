package com.starter.solana.service.scraperV2.gmgn.trendingCoins.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrendingCoinData {
    private List<CoinRank> rank;
}