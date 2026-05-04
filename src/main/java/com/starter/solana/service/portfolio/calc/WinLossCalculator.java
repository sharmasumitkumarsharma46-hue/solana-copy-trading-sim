package com.starter.solana.service.portfolio.calc;

import com.starter.solana.service.portfolio.dto.WinLossStats;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class WinLossCalculator {
    public WinLossStats findWinLossStats(List<Double> pnl) {
        List<Double> wins = new ArrayList<>();
        List<Double> losses = new ArrayList<>();

        pnl.forEach(result -> {
            if (result > 0) {
                wins.add(result);
            } else if (result < 0) {
                losses.add(Math.abs(result));
            }
        });

        return findWinLossStats(wins, losses);
    }

    public WinLossStats findWinLossStats(List<Double> wins, List<Double> losses) {
        double averageWin = wins.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);

        double averageLoss = losses.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);

        double medianWin = calculateMedian(wins);
        double medianLoss = calculateMedian(losses);

        return new WinLossStats(averageWin, averageLoss, medianWin, medianLoss);
    }

    private double calculateMedian(List<Double> values) {
        if (values.isEmpty())
            return 0.0;

        Collections.sort(values);

        int size = values.size();
        if (size % 2 == 0)
            return (values.get(size/2 - 1) + values.get(size/2)) / 2;
        else
            return values.get(size/2);

    }
}
