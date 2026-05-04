package com.starter.solana.service.trading.service;

import com.starter.solana.service.scraperV2.gmgn.ohlcv.dto.OhlcvData;
import com.starter.solana.service.trading.model.Trade;
import com.starter.solana.service.trading.model.TradeProfile;
import lombok.Builder;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TradeProfileAnalyzer {
    public List<TradeProfile> analyzeTradeProfiles(List<Trade> trades) {
        if (trades.isEmpty())
            return Collections.emptyList();

        List<TradeProfile> profiles = new ArrayList<>();
        List<TradeStats> tradeStats = trades.stream()
                .map(this::calculateTradeStats)
                .collect(Collectors.toList());

        // Ultra Conservative
        profiles.add(generateProfile(tradeStats, 10, 90));
        profiles.add(generateProfile(tradeStats, 15, 85));
        profiles.add(generateProfile(tradeStats, 20, 80));

        // Conservative
        profiles.add(generateProfile(tradeStats, 25, 75));
        profiles.add(generateProfile(tradeStats, 30, 70));
        profiles.add(generateProfile(tradeStats, 35, 65));

        // Moderate
        profiles.add(generateProfile(tradeStats, 40, 60));
        profiles.add(generateProfile(tradeStats, 45, 55));
        profiles.add(generateProfile(tradeStats, 50, 50));
        profiles.add(generateProfile(tradeStats, 55, 45));
        profiles.add(generateProfile(tradeStats, 60, 40));

        // Aggressive
        profiles.add(generateProfile(tradeStats, 65, 35));
        profiles.add(generateProfile(tradeStats, 70, 30));
        profiles.add(generateProfile(tradeStats, 75, 25));

        // Ultra Aggressive
        profiles.add(generateProfile(tradeStats, 80, 20));
        profiles.add(generateProfile(tradeStats, 85, 15));
        profiles.add(generateProfile(tradeStats, 90, 10));

        // Additional with lower SL and higher TP
        profiles.add(generateProfile(tradeStats, 90, 30));
        profiles.add(generateProfile(tradeStats, 85, 25));
        profiles.add(generateProfile(tradeStats, 80, 20));
        profiles.add(generateProfile(tradeStats, 75, 15));
        profiles.add(generateProfile(tradeStats, 70, 10));

        profiles.add(generateProfile(tradeStats, 60, 30));
        profiles.add(generateProfile(tradeStats, 50, 25));
        profiles.add(generateProfile(tradeStats, 40, 20));
        profiles.add(generateProfile(tradeStats, 30, 15));

        profiles.add(generateProfile(tradeStats, 100, 20));
        profiles.add(generateProfile(tradeStats, 95, 15));
        profiles.add(generateProfile(tradeStats, 90, 10));
        profiles.add(generateProfile(tradeStats, 85, 5));

        return profiles;
    }

    @Data
    @Builder
    private static class TradeStats {
        private double entryPrice;
        private double exitPrice;
        private List<OhlcvData> priceData;
        private double profitPercent;
        private double maxDrawdown;
        private double maxProfit;
        private long tradeDuration;
        private double volume;
    }

    private TradeStats calculateTradeStats(Trade trade) {
        double entryPrice = trade.getAverageEntryPriceUsd().doubleValue();
        double exitPrice = trade.getAverageExitPriceUsd().doubleValue();

        List<OhlcvData> priceData = trade.getPriceData();
        double maxPrice = priceData.stream()
                .mapToDouble(OhlcvData::getHigh)
                .max()
                .orElse(entryPrice);
        double minPrice = priceData.stream()
                .mapToDouble(OhlcvData::getLow)
                .min()
                .orElse(entryPrice);

        return TradeStats.builder()
                .entryPrice(entryPrice)
                .exitPrice(exitPrice)
                .priceData(priceData)
                .profitPercent(((exitPrice - entryPrice) / entryPrice) * 100)
                .maxDrawdown(((minPrice - entryPrice) / entryPrice) * 100)
                .maxProfit(((maxPrice - entryPrice) / entryPrice) * 100)
                .tradeDuration(trade.getExitTimestamp() - trade.getEntryTimestamp())
                .volume(calculateTradeVolume(trade))
                .build();
    }

    private TradeProfile generateProfile(List<TradeStats> stats, double tpPercentile, double slPercentile) {
        List<Double> maxPossibleProfits = getProfitLevels(stats);
        List<Double> maxPossibleDrawdowns = getDrawdownLevels(stats);

        double tp = calculatePercentile(maxPossibleProfits, tpPercentile);
        double sl = calculatePercentile(maxPossibleDrawdowns, slPercentile);
        double winRate = calculateWinRate(stats, tp, sl);
        double riskReward = Math.abs(tp / sl);

        TradeProfile.RiskLevel riskLevel = determineRiskLevel(tpPercentile);

        return TradeProfile.builder()
                .numberOfTrades(stats.size())
                .takeProfit(tp)
                .stopLoss(sl)
                .estimatedWinRate(winRate)
                .riskRewardRatio(riskReward)
                .riskLevel(riskLevel)
                .expectedValue(calculateExpectedValue(tp, sl, winRate))
                .build();
    }


    private TradeProfile.RiskLevel determineRiskLevel(double tpPercentile) {
        if (tpPercentile <= 15) return TradeProfile.RiskLevel.ULTRA_CONSERVATIVE;
        if (tpPercentile <= 35) return TradeProfile.RiskLevel.CONSERVATIVE;
        if (tpPercentile <= 60) return TradeProfile.RiskLevel.MODERATE;
        if (tpPercentile <= 75) return TradeProfile.RiskLevel.AGGRESSIVE;
        return TradeProfile.RiskLevel.ULTRA_AGGRESSIVE;
    }

    private double calculateExpectedValue(double tp, double sl, double winRate) {
        return (tp * winRate) - (Math.abs(sl) * (1 - winRate));
    }

    private double calculatePercentile(List<Double> values, double percentile) {
        if (values.isEmpty()) return 0.0;
        Collections.sort(values);
        int index = (int) Math.ceil(percentile / 100.0 * values.size()) - 1;
        return values.get(Math.max(0, index));
    }

    private double calculateTradeVolume(Trade trade) {
        return trade.getEntrySwaps().stream()
                .mapToDouble(swap -> swap.getFromTokenAmount().doubleValue())
                .sum();
    }

    private List<Double> getProfitLevels(List<TradeStats> stats) {
        return stats.stream()
                .map(TradeStats::getMaxProfit)
                .collect(Collectors.toList());
    }

    private List<Double> getDrawdownLevels(List<TradeStats> stats) {
        return stats.stream()
                .map(TradeStats::getMaxDrawdown)
                .collect(Collectors.toList());
    }

    private double calculateWinRate(List<TradeStats> stats, double tp, double sl) {
        long totalValidTrades = 0;
        long successfulTrades = 0;

        for (TradeStats stat : stats) {
            double entryPrice = stat.getEntryPrice();
            boolean levelReached = false;

            for (OhlcvData candle : stat.getPriceData()) {
                if (((candle.getHigh() - entryPrice) / entryPrice * 100) >= tp) {
                    successfulTrades++;
                    totalValidTrades++;
                    levelReached = true;
                    break;
                }

                if (((candle.getLow() - entryPrice) / entryPrice * 100) <= -Math.abs(sl)) {
                    totalValidTrades++;
                    levelReached = true;
                    break;
                }
            }

        }

        if (totalValidTrades == 0)
            return 0.0;

        return (double) successfulTrades / totalValidTrades;
    }
}
