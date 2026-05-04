package com.starter.solana.service.portfolio;

import com.starter.solana.service.notion.dto.PromisingWallets;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "portfolio_stats")
public class PortfolioStats implements PromisingWallets {
    @Id
    private String id;
    @Indexed(unique = true)
    private String walletAddress;
    private double totalOrders;
    private double filteredOrders;
    private double totalTrades;
    private double winTrades;
    private double lossTrades;
    private double netProfit;
    private double roi;
    private double fixedRoi;
    private double averageBuyAmount;
    private int longestPositiveStreak;
    private int longestNegativeStreak;
    private double maxProfit;
    private double maxDrawdown;
    private double averageWin;
    private double averageLoss;
    private double medianWin;
    private double medianLoss;
    private double winRate;
    private long uniqueTradingDays;
    private double averageOrdersPerDay;
    private int fastOrders;
    private double averagePurchasesBeforeSale;
    private int maxPurchasesBeforeSale;

    @Override
    public String getFullReport() {
        return PortfolioStatsFormatter.format(this);
    }
}