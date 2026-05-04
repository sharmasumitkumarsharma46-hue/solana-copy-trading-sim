package com.starter.solana.service.analyzer.gmgn;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SmartMoneyAnalysis {
    private String walletAddress;
    private double pnl7d;
    private double realizedProfit7d;
    private double winrate7d;
    private double unrealizedProfits;
    private double totalProfit;
    private int buys7d;
    private int sells7d;
    private double avgBuySum;
    private double solBalance;
    private int uniqueTokens;
}
