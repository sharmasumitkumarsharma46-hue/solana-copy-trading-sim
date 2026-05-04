package com.starter.solana.service.scraper.geckoterminal;

import com.starter.solana.service.scraper.TokenAddress;
import com.starter.solana.service.scraper.ScrapedData;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GeckoTerminalData implements ScrapedData, TokenAddress {
    private String address;
    private String poolAddress;
    private String tokenName;
    private String pairInfo;
    private double price;
    private String age;
    private long transactions;
    private double priceChange1h;
    private double priceChange6h;
    private double priceChange24h;
    private double priceChange7d;
    private double volume24h;
    private double volume7d;
    private double liquidity;
    private double fdv;
}