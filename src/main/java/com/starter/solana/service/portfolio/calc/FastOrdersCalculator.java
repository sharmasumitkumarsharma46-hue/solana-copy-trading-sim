package com.starter.solana.service.portfolio.calc;

import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction.SwapDirection;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class FastOrdersCalculator {

    private static final long FAST_ORDER_THRESHOLD_SEC = 10;

    public int calculateFastOrders(Map<String, List<PortfolioSwapTransaction>> groupedTrades) {
        if (groupedTrades == null || groupedTrades.isEmpty()) {
            return 0;
        }

        int totalFastOrders = 0;

        for (List<PortfolioSwapTransaction> trades : groupedTrades.values()) {
            totalFastOrders += countFastOrdersForToken(trades);
        }

        return totalFastOrders;
    }

    private int countFastOrdersForToken(List<PortfolioSwapTransaction> trades) {
        int fastOrders = 0;

        for (int i = 0; i < trades.size(); i++) {
            PortfolioSwapTransaction currentTrade = trades.get(i);

            if (currentTrade.getDirection() == SwapDirection.SOL_TO_TOKEN) {

                for (int j = i + 1; j < trades.size(); j++) {
                    PortfolioSwapTransaction potentialSale = trades.get(j);

                    if (potentialSale.getDirection() == SwapDirection.TOKEN_TO_SOL) {
                        long timeDifference = potentialSale.getBlockTimestampSec() - currentTrade.getBlockTimestampSec();

                        if (timeDifference <= FAST_ORDER_THRESHOLD_SEC) {
                            fastOrders++;
                        }
                        break;
                    }
                }
            }
        }

        return fastOrders;
    }
}