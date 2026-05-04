package com.starter.solana.service.portfolio.calc;

import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction.SwapDirection;
import com.starter.solana.service.portfolio.dto.PurchasesBeforeSaleMetrics;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class PurchasesBeforeSaleCalculator {
    public PurchasesBeforeSaleMetrics calculate(Map<String, List<PortfolioSwapTransaction>> groupedTrades) {
        if (groupedTrades == null || groupedTrades.isEmpty()) {
            return new PurchasesBeforeSaleMetrics(0.0, 0);
        }

        int totalSales = 0;
        int totalPurchasesBeforeSales = 0;
        int maxPurchasesBeforeSale = 0;

        for (List<PortfolioSwapTransaction> trades : groupedTrades.values()) {
            TokenMetrics tokenMetrics = calculateForToken(trades);
            totalSales += tokenMetrics.salesCount;
            totalPurchasesBeforeSales += tokenMetrics.totalPurchases;
            maxPurchasesBeforeSale = Math.max(maxPurchasesBeforeSale, tokenMetrics.maxPurchases);
        }

        double averagePurchases = totalSales > 0 ? 
            (double) totalPurchasesBeforeSales / totalSales : 0.0;

        return new PurchasesBeforeSaleMetrics(averagePurchases, maxPurchasesBeforeSale);
    }

    private record TokenMetrics(int salesCount, int totalPurchases, int maxPurchases) {}

    private TokenMetrics calculateForToken(List<PortfolioSwapTransaction> trades) {
        int salesCount = 0;
        int totalPurchases = 0;
        int maxPurchases = 0;
        int currentPurchases = 0;

        for (PortfolioSwapTransaction trade : trades) {
            if (trade.getDirection() == SwapDirection.SOL_TO_TOKEN) {
                currentPurchases++;
            } else if (trade.getDirection() == SwapDirection.TOKEN_TO_SOL) {
                if (currentPurchases > 0) {
                    salesCount++;
                    totalPurchases += currentPurchases;
                    maxPurchases = Math.max(maxPurchases, currentPurchases);
                    currentPurchases = 0;
                }
            }
        }

        return new TokenMetrics(salesCount, totalPurchases, maxPurchases);
    }
}