package com.starter.solana.service.portfolio.calc;

import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class TradingDaysCalculator {
    public int calculateUniqueTradingDays(List<PortfolioSwapTransaction> allTrades) {
        if (allTrades.isEmpty())
            return 0;

        Set<LocalDate> uniqueTradingDays = allTrades.stream()
                .map(trade -> Instant.ofEpochSecond(trade.getBlockTimestampSec())
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate())
                .collect(Collectors.toSet());

        return uniqueTradingDays.size();
    }
}