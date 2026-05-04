package com.starter.solana.service.scraper.gmgn.topTraders;

import com.starter.solana.service.scraper.ScrapedData;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TopTradersData implements ScrapedData {
    private String address;
    private String balance;
    private String bought;
    private String sold;
    private String pnl;
    private String pnlPercent;
    private String realized;
    private String realizedPercent;
    private String unrealized;
    private String averageCost;
    private String averageSold;
    private String boughtTxnCount;
    private String soldTxnCount;
    private String timeAgo;
}