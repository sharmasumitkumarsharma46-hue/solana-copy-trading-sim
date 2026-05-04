package com.starter.solana.service.stats.dbotx;


import com.starter.solana.service.dbot.records.dto.DbotxTransaction;
import com.starter.solana.service.stats.dbotx.calc.BasicMetricsService;
import com.starter.solana.service.stats.dbotx.calc.CostService;
import com.starter.solana.service.stats.dbotx.calc.FailedService;
import com.starter.solana.service.stats.dbotx.calc.PriceDifferentService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class DbotxStatsCalculator {
    private final BasicMetricsService basicMetricsService;
    private final CostService costService;
    private final PriceDifferentService priceDifferentService;
    private final FailedService failedService;

    public DbotxStatsCalculator(BasicMetricsService basicMetricsService, CostService costService, PriceDifferentService priceDifferentService, FailedService failedService) {
        this.basicMetricsService = basicMetricsService;
        this.costService = costService;
        this.priceDifferentService = priceDifferentService;
        this.failedService = failedService;
    }

    DbotxStats calculateStats(String myWallet, String targetWallet, double buyPriorityFee, double sellPriorityFee, List<DbotxTransaction> successDbotxTransactions, List<DbotxTransaction> failedDbotxTransactions) {
        BigDecimal count = basicMetricsService.count(successDbotxTransactions);
        BigDecimal totalVolume = basicMetricsService.totalVolume(successDbotxTransactions);
        BigDecimal roi = basicMetricsService.roi(successDbotxTransactions);
        BigDecimal pnl = basicMetricsService.pnl(successDbotxTransactions);

        BigDecimal averagePriceDifferent = priceDifferentService.averagePriceDifferent(successDbotxTransactions);
        BigDecimal maxPriceDifferent = priceDifferentService.maxPriceDifferent(successDbotxTransactions);
        BigDecimal minPriceDifferent = priceDifferentService.minPriceDifferent(successDbotxTransactions);
        BigDecimal buyAveragePriceDifferent = priceDifferentService.buyAveragePriceDifferent(successDbotxTransactions);
        BigDecimal sellAveragePriceDifferent = priceDifferentService.sellAveragePriceDifferent(successDbotxTransactions);
        BigDecimal weightedAveragePriceDifferent = priceDifferentService.weightedAveragePriceDifferent(successDbotxTransactions);

        BigDecimal gasFeesCost = costService.gasFeesCost(successDbotxTransactions, buyPriorityFee, sellPriorityFee);
        BigDecimal platformFeesCost = costService.platformFeesCost(successDbotxTransactions);

        BigDecimal failedCount = failedService.failedTransactions(failedDbotxTransactions);

        return DbotxStats.builder()
                .myWalletAddress(myWallet)
                .targetWalletAddress(targetWallet)
                .count(count)
                .totalVolume(totalVolume)
                .roi(roi)
                .roiWithoutFees(roi.subtract(gasFeesCost).subtract(platformFeesCost))
                .pnl(pnl)
                .pnlWithoutFees(pnl.subtract(gasFeesCost).subtract(platformFeesCost))
                .averagePriceDifferent(averagePriceDifferent)
                .maxPriceDifferent(maxPriceDifferent)
                .minPriceDifferent(minPriceDifferent)
                .buyAveragePriceDifferent(buyAveragePriceDifferent)
                .sellAveragePriceDifferent(sellAveragePriceDifferent)
                .weightedAveragePriceDifferent(weightedAveragePriceDifferent)
                .gasFeesCost(gasFeesCost)
                .platformFeesCost(platformFeesCost)
                .failedCount(failedCount)
                .build();
    }

}
