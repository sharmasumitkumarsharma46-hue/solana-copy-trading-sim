package com.starter.solana.service.stats.solscan;

import com.starter.solana.service.comparison.MatchProcessingService;
import com.starter.solana.service.comparison.MatchedTransaction;
import com.starter.solana.service.stats.solscan.calc.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class SolscanStatsCalculator {

    private final TransactionMetricsCalculator metricsCalculator;
    private final PriceDifferenceCalculator priceDifferenceCalculator;
    private final ProfitabilityCalculator profitabilityCalculator;
    private final BlockDifferenceCalculator blockDifferenceCalculator;
    private final GasFeeCalculator gasFeeCalculator;

    public SolscanStatsCalculator(TransactionMetricsCalculator metricsCalculator, PriceDifferenceCalculator priceDifferenceCalculator, ProfitabilityCalculator profitabilityCalculator, BlockDifferenceCalculator blockDifferenceCalculator, GasFeeCalculator gasFeeCalculator) {
        this.metricsCalculator = metricsCalculator;
        this.priceDifferenceCalculator = priceDifferenceCalculator;
        this.profitabilityCalculator = profitabilityCalculator;
        this.blockDifferenceCalculator = blockDifferenceCalculator;
        this.gasFeeCalculator = gasFeeCalculator;
    }

    public SolscanStats calculateStats(String myWallet, String targetWallet, MatchProcessingService.MatchingStats matchingStats, BigDecimal buyFee, BigDecimal sellFee) {
        List<MatchedTransaction> matchedTransactions = matchingStats.getProcessedMatches();

        BigDecimal count = BigDecimal.valueOf(matchedTransactions.size());
        BigDecimal unmatchedTxsCount = BigDecimal.valueOf(matchingStats.getUnmatchedTransactions());
        BigDecimal totalVolume = metricsCalculator.calculateTotalVolume(matchedTransactions);
        BigDecimal gasFeesCost = gasFeeCalculator.calculateBuyGasFee(matchedTransactions, buyFee)
                .add(gasFeeCalculator.calculateSellGasFee(matchedTransactions, sellFee));

        BigDecimal roi = profitabilityCalculator.calculateRoi(matchedTransactions);
        BigDecimal pnl = profitabilityCalculator.calculatePnl(matchedTransactions);

        BigDecimal averagePriceDifferent = priceDifferenceCalculator.calculateAveragePriceDifference(matchedTransactions);
        BigDecimal maxPriceDifferent = priceDifferenceCalculator.calculateMaxPriceDifference(matchedTransactions);
        BigDecimal minPriceDifferent = priceDifferenceCalculator.calculateMinPriceDifference(matchedTransactions);
        BigDecimal buyAveragePriceDifferent = priceDifferenceCalculator.calculateBuyAveragePriceDifference(matchedTransactions);
        BigDecimal sellAveragePriceDifferent = priceDifferenceCalculator.calculateSellAveragePriceDifference(matchedTransactions);
        BigDecimal weightedAveragePriceDifferent = priceDifferenceCalculator.calculateWeightedAveragePriceDifference(matchedTransactions);

        BigDecimal averageBlockDifference = blockDifferenceCalculator.calculateAverageBlockDifference(matchedTransactions);
        BigDecimal maxBlockDifference = blockDifferenceCalculator.calculateMaxBlockDifference(matchedTransactions);
        BigDecimal minBlockDifference = blockDifferenceCalculator.calculateMinBlockDifference(matchedTransactions);
        BigDecimal buyAverageBlockDifference = blockDifferenceCalculator.calculateBuyAverageBlockDifference(matchedTransactions);
        BigDecimal sellAverageBlockDifference = blockDifferenceCalculator.calculateSellAverageBlockDifference(matchedTransactions);

        return SolscanStats.builder()
                .myWalletAddress(myWallet)
                .targetWalletAddress(targetWallet)
                .count(count)
                .unmatchedTxsCount(unmatchedTxsCount)
                .totalVolume(totalVolume)
                .roi(roi)
                .roiWithoutFees(roi.subtract(gasFeesCost))
                .pnl(pnl)
                .pnlWithoutFees(pnl.subtract(gasFeesCost))
                .averagePriceDifferent(averagePriceDifferent)
                .maxPriceDifferent(maxPriceDifferent)
                .minPriceDifferent(minPriceDifferent)
                .buyAveragePriceDifferent(buyAveragePriceDifferent)
                .sellAveragePriceDifferent(sellAveragePriceDifferent)
                .weightedAveragePriceDifferent(weightedAveragePriceDifferent)
                .gasFeesCost(gasFeesCost)
                .averageBlockDifference(averageBlockDifference)
                .maxBlockDifference(maxBlockDifference)
                .minBlockDifference(minBlockDifference)
                .buyAverageBlockDifference(buyAverageBlockDifference)
                .sellAverageBlockDifference(sellAverageBlockDifference)
                .build();
    }
}
