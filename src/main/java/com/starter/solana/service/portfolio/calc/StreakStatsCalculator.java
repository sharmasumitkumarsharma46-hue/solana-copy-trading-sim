package com.starter.solana.service.portfolio.calc;

import com.starter.solana.service.portfolio.dto.StreaksStats;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StreakStatsCalculator {
    public StreaksStats findLongestStreaks(List<Double> pnl) {
        int currentPositiveStreak = 0;
        int maxPositiveStreak = 0;
        int currentNegativeStreak = 0;
        int maxNegativeStreak = 0;

        for (Double value : pnl) {
            if (value > 0.0) {
                currentPositiveStreak++;
                currentNegativeStreak = 0;
                maxPositiveStreak = Math.max(maxPositiveStreak, currentPositiveStreak);
            } else if (value < 0.0) {
                currentNegativeStreak++;
                currentPositiveStreak = 0;
                maxNegativeStreak = Math.max(maxNegativeStreak, currentNegativeStreak);
            } else {
                currentPositiveStreak = 0;
                currentNegativeStreak = 0;
            }
        }

        return new StreaksStats(maxPositiveStreak, maxNegativeStreak);
    }
}
