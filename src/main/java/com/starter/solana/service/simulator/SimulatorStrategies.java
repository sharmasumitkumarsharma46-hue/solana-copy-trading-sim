package com.starter.solana.service.simulator;

import com.starter.solana.service.cache.OhlcvCacheService;
import com.starter.solana.service.portfolio.SwapGroupingService;
import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.dto.OhlcvData;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.service.OhlcvResolution;
import com.starter.solana.service.simulator.strategies.TradingStrategy;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SimulatorStrategies {
    private final SimulatorService simulatorService;
    private final List<TradingStrategy> strategies;
    private final OhlcvCacheService ohlcvCacheService;

    public SimulatorStrategies(SimulatorService simulatorService, List<TradingStrategy> strategies, OhlcvCacheService ohlcvCacheService) {
        this.simulatorService = simulatorService;
        this.strategies = strategies;
        this.ohlcvCacheService = ohlcvCacheService;
    }

    public List<SimulatorService.SimulationResult> simulateMultipleStrategiesSortedByRoi(String walletAddress, int limit) {
        List<PortfolioSwapTransaction> swaps = simulatorService.fetchAndPreprocessSwaps(walletAddress, limit);
        Map<String, List<PortfolioSwapTransaction>> groupedBuySwaps = SwapGroupingService.groupBuySwapsByToken(swaps);
        List<PortfolioSwapTransaction> flatBuySwaps = groupedBuySwaps.values()
                .stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());

        preloadOhlcvData(flatBuySwaps);

        // Teraz wykonaj symulacje rwnolegle
        return strategies.parallelStream()
                .flatMap(strategy -> strategy.getParameters().parallelStream()
                        .map(params -> simulatorService.simulateStrategy(walletAddress, limit, params)))
                .sorted((r1, r2) -> Double.compare(calculateROI(r2), calculateROI(r1)))
                .collect(Collectors.toList());
    }

    private void preloadOhlcvData(List<PortfolioSwapTransaction> swaps) {
        // Znajd unikalne tokeny i przedziay czasowe
        swaps.forEach(swap -> {
                    String tokenAddress = swap.getToTokenAddress();
                    long timestampFrom = swap.getBlockTimestampSec();
                    // Uywamy najduszego moliwego okna czasowego ze wszystkich strategii
                    long timestampTo = timestampFrom + (3000 * 15); // maksymalne okno czasowe

                    // Wstpne zaadowanie do cache
                    List<OhlcvData> ohlcvData = ohlcvCacheService.getOhlcvData(
                            tokenAddress,
                            timestampFrom,
                            timestampTo,
                            OhlcvResolution.FIFTEEN_SECONDS
                    );

                    System.out.print("wait");
                });
    }

    private double calculateROI(SimulatorService.SimulationResult result) {
        if (result.getPortfolioStats() == null) {
            return Double.NEGATIVE_INFINITY;
        }
        return result.getPortfolioStats().getRoi();
    }
}
