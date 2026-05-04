package com.starter.solana.service.portfolio.calc;

import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
public class AvgOrdersPerDayCalculator {
    public double calculateAverageOrdersPerDay(List<PortfolioSwapTransaction> allTrades) {
        if (allTrades.isEmpty())
            return 0.0;

        LocalDateTime firstDate = Instant.ofEpochSecond(allTrades.getFirst().getBlockTimestampSec())
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();

        LocalDateTime lastDate = Instant.ofEpochSecond(allTrades.getLast().getBlockTimestampSec())
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();

        long daysBetween = ChronoUnit.DAYS.between(firstDate, lastDate) + 1;

        return (double) allTrades.size() / daysBetween;
    }
}
