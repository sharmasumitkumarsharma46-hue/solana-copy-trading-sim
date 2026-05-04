package com.starter.solana.service.scraper.gmgn.trendingCoins;

import com.starter.solana.service.scraper.TokenAddress;
import com.starter.solana.service.scraper.ScrapedData;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrendingCoinsData implements TokenAddress, ScrapedData {
    private String address;
    private int ageInMinutes;
    private double liquidity;
    private double mcap;
    private double holders;
    private int transactions;
    private int buyTransactions;
    private int sellTransactions;
    private double volume;
    private double price;
    private boolean noMint;
    private boolean blacklist;
    private boolean burnt;
    private double top10;
    private double insiders;
}
