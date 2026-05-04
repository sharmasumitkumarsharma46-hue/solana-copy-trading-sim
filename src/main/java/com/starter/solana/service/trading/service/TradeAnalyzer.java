package com.starter.solana.service.trading.service;

import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.dto.OhlcvData;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.service.OhlcvService;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.service.OhlcvResolution;
import com.starter.solana.service.trading.model.Trade;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class TradeAnalyzer {
    private final OhlcvService ohlcvService;

    public TradeAnalyzer(OhlcvService ohlcvService) {
        this.ohlcvService = ohlcvService;
    }

    public List<Trade> identifyTrades(Map<String, List<PortfolioSwapTransaction>> groupedSwaps) {
        return groupedSwaps.entrySet().stream()
                .map(entry -> analyzeTrades(entry.getKey(), entry.getValue()))
                .filter(trade -> !trade.getEntrySwaps().isEmpty() && !trade.getExitSwaps().isEmpty())
                .collect(Collectors.toList());
    }

    private Trade analyzeTrades(String tokenAddress, List<PortfolioSwapTransaction> swaps) {
        List<PortfolioSwapTransaction> entrySwaps = swaps.stream()
                .filter(swap -> swap.getDirection() == PortfolioSwapTransaction.SwapDirection.SOL_TO_TOKEN)
                .toList();

        List<PortfolioSwapTransaction> exitSwaps = swaps.stream()
                .filter(swap -> swap.getDirection() == PortfolioSwapTransaction.SwapDirection.TOKEN_TO_SOL)
                .toList();

        if (entrySwaps.isEmpty() || exitSwaps.isEmpty()) {
            return Trade.builder()
                    .tokenAddress(tokenAddress)
                    .entrySwaps(entrySwaps)
                    .exitSwaps(exitSwaps)
                    .build();
        }

        long firstSwapTimestamp = entrySwaps.stream()
                .mapToLong(PortfolioSwapTransaction::getBlockTimestampSec)
                .min()
                .orElse(0L);

        long limitTimestamp = firstSwapTimestamp + 3000L; //plus 50 minutes

        List<OhlcvData> ohlcvData = ohlcvService.getOhlcvData(
                tokenAddress,
                firstSwapTimestamp,
                limitTimestamp,
                OhlcvResolution.ONE_SECOND
        );

        return Trade.builder()
                .tokenAddress(tokenAddress)
                .entrySwaps(entrySwaps)
                .exitSwaps(exitSwaps)
                .priceData(ohlcvData)
                .build();
    }
}