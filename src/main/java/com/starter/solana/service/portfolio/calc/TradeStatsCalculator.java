package com.starter.solana.service.portfolio.calc;

import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import com.starter.solana.service.portfolio.dto.TradeStats;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class TradeStatsCalculator {

    private final PnLCalculator pnlCalculator;

    public TradeStatsCalculator(PnLCalculator pnlCalculator) {
        this.pnlCalculator = pnlCalculator;
    }

    public TradeStats calculateTradeStats(Map<String, List<PortfolioSwapTransaction>> groupedAllSwapsByToken) {
        List<Double> pnl = pnlCalculator.calculatePnLList(groupedAllSwapsByToken);

        int totalTrades = pnl.size();
        int winTrades = pnl.stream().filter(value -> value > 0).toArray().length;
        int lossTrades = pnl.stream().filter(value -> value < 0).toArray().length;

        return new TradeStats(totalTrades, winTrades, lossTrades);
    }

}
