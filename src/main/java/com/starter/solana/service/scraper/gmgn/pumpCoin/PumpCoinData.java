package com.starter.solana.service.scraper.gmgn.pumpCoin;

import com.starter.solana.service.scraper.TokenAddress;
import com.starter.solana.service.scraper.ScrapedData;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PumpCoinData implements TokenAddress, ScrapedData {
    private String address;
    private int rank;
    private double volume;
    private double buyVolume;
    private int buyTransactions;
    private double sellVolume;
    private int sellTransactions;
    private double volumeIncrease;
    private double price;
    private double priceIncrease;
}
