package com.starter.solana.service.simulator;

import com.starter.solana.service.cache.OhlcvCacheService;
import com.starter.solana.service.portfolio.PortfolioService;
import com.starter.solana.service.portfolio.PortfolioStats;
import com.starter.solana.service.portfolio.SwapGroupingService;
import com.starter.solana.service.portfolio.mapper.SolscanToPortfolioSwapMapper;
import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.dto.OhlcvData;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.service.OhlcvResolution;
import com.starter.solana.service.solscan.service.WalletDefiActivityService;
import lombok.Builder;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j
@Service
public class SimulatorService {
    private final WalletDefiActivityService walletDefiActivityService;
    private final SolscanToPortfolioSwapMapper solscanToPortfolioSwapMapper;
    private final OhlcvCacheService ohlcvCacheService;
    private final PortfolioService portfolioService;

    public SimulatorService(WalletDefiActivityService walletDefiActivityService, SolscanToPortfolioSwapMapper solscanToPortfolioSwapMapper, OhlcvCacheService ohlcvCacheService, PortfolioService portfolioService) {
        this.walletDefiActivityService = walletDefiActivityService;
        this.solscanToPortfolioSwapMapper = solscanToPortfolioSwapMapper;
        this.ohlcvCacheService = ohlcvCacheService;
        this.portfolioService = portfolioService;
    }

    @Data
    @Builder
    public static class SimulationParams {
        private List<TakeProfitLevel> takeProfitLevels;
        private double stopLoss;
        private int timeWindowSeconds;

        @Data
        @Builder
        public static class TakeProfitLevel {
            private double percentage;
            private double portfolioPercentage;
        }
    }

    @Data
    @Builder
    public static class SimulationResult {
        private List<PortfolioSwapTransaction> allTransactions;
        private Map<String, List<PortfolioSwapTransaction>> groupedByToken;
        private PortfolioStats portfolioStats;
        private SimulationParams params;
    }

    public SimulationResult simulateStrategy(String walletAddress, int limit, SimulationParams params) {
        List<PortfolioSwapTransaction> swaps = fetchAndPreprocessSwaps(walletAddress, limit);
        Map<String, List<PortfolioSwapTransaction>> groupedBuySwaps = SwapGroupingService.groupBuySwapsByToken(swaps);
        Map<String, List<PortfolioSwapTransaction>> simulatedSells = simulateSells(groupedBuySwaps, params);
        
        List<PortfolioSwapTransaction> allTransactions = combineSwaps(groupedBuySwaps, simulatedSells);
        Map<String, List<PortfolioSwapTransaction>> groupedAllSwaps = SwapGroupingService.groupAllSwapsByToken(allTransactions);
        
        int filteredOrders = calculateFilteredOrders(walletAddress, limit, allTransactions);
        PortfolioStats stats = portfolioService.generatePortfolioStats(walletAddress, filteredOrders, allTransactions, groupedAllSwaps);
        
        return SimulationResult.builder()
                .portfolioStats(stats)
                .params(params)
                .build();
    }

    private int calculateFilteredOrders(String walletAddress, int limit, List<PortfolioSwapTransaction> processedTransactions) {
        int totalOriginalOrders = walletDefiActivityService.getWalletDefiSwapActivity(walletAddress, limit).size();
        int processedOrdersCount = processedTransactions.size();
        return totalOriginalOrders - processedOrdersCount;
    }

    public List<PortfolioSwapTransaction> fetchAndPreprocessSwaps(String walletAddress, int limit) {
        return walletDefiActivityService.getWalletDefiSwapActivity(walletAddress, limit).stream()
                .map(solscanToPortfolioSwapMapper::map)
                .filter(Objects::nonNull)
                .filter(swap -> swap.getDirection() != PortfolioSwapTransaction.SwapDirection.TOKEN_TO_TOKEN)
                .sorted(Comparator.comparing(PortfolioSwapTransaction::getBlockTimestampSec))
                .toList();
    }

    private Map<String, List<PortfolioSwapTransaction>> simulateSells(Map<String, List<PortfolioSwapTransaction>> groupedBuySwaps,
                                                                      SimulationParams params) {
        return groupedBuySwaps.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> simulateTokenSells(entry.getKey(), entry.getValue(), params)
                ));
    }

    private List<PortfolioSwapTransaction> simulateTokenSells(String token,
                                                              List<PortfolioSwapTransaction> buySwaps,
                                                              SimulationParams params) {
        return buySwaps.stream()
                .flatMap(buySwap -> simulateSingleSell(token, buySwap, params).stream())
                .collect(Collectors.toList());
    }

    private List<PortfolioSwapTransaction> simulateSingleSell(String tokenAddress,
                                                              PortfolioSwapTransaction buySwap,
                                                              SimulationParams params) {
        double entryPrice = calculateEntryPrice(buySwap);
        List<OhlcvData> priceData = fetchPriceData(tokenAddress, buySwap, params.getTimeWindowSeconds());

        List<PortfolioSwapTransaction> sellTransactions = new ArrayList<>();
        BigDecimal remainingAmount = buySwap.getToTokenAmount();

        for (OhlcvData candle : priceData) {
            // Check stop loss
            if (calculatePriceChange(candle.getLow(), entryPrice) <= -params.getStopLoss()) {
                if (remainingAmount.compareTo(BigDecimal.ZERO) > 0) {
                    sellTransactions.add(createSellTransaction(
                            tokenAddress,
                            buySwap,
                            entryPrice,
                            -params.getStopLoss(),
                            candle.getTime(),
                            remainingAmount
                    ));
                    break;
                }
            }

            // Check take profits
            for (SimulationParams.TakeProfitLevel level : params.getTakeProfitLevels()) {
                if (calculatePriceChange(candle.getHigh(), entryPrice) >= level.getPercentage()) {
                    BigDecimal amountToSell = buySwap.getToTokenAmount()
                            .multiply(BigDecimal.valueOf(level.getPortfolioPercentage()));

                    if (amountToSell.compareTo(remainingAmount) > 0) {
                        amountToSell = remainingAmount;
                    }

                    if (amountToSell.compareTo(BigDecimal.ZERO) > 0) {
                        sellTransactions.add(createSellTransaction(
                                tokenAddress,
                                buySwap,
                                entryPrice,
                                level.getPercentage(),
                                candle.getTime(),
                                amountToSell
                        ));

                        remainingAmount = remainingAmount.subtract(amountToSell);
                    }
                }
            }
        }

        return sellTransactions;
    }

    private double calculateEntryPrice(PortfolioSwapTransaction buySwap) {
        return BigDecimal.valueOf(buySwap.getDollarValue())
                .divide(buySwap.getToTokenAmount(),12, RoundingMode.HALF_UP)
                .doubleValue();
    }

    private List<OhlcvData> fetchPriceData(String tokenAddress, PortfolioSwapTransaction buySwap, int timeWindow) {
        return ohlcvCacheService.getOhlcvData(
                tokenAddress,
                buySwap.getBlockTimestampSec(),
                buySwap.getBlockTimestampSec() + timeWindow,
                OhlcvResolution.ONE_SECOND
        );
    }

    private double calculatePriceChange(double currentPrice, double entryPrice) {
        return (currentPrice - entryPrice) / entryPrice;
    }

    private PortfolioSwapTransaction createSellTransaction(String tokenAddress, PortfolioSwapTransaction buySwap, double entryPrice, double priceChange, long exitTime, BigDecimal amount) {
        double exitPrice = entryPrice * (1 + priceChange);
        double exitValue = exitPrice * amount.doubleValue();

        return PortfolioSwapTransaction.builder()
                .blockTimestampSec(exitTime / 1000)
                .fromTokenAddress(tokenAddress)
                .toTokenAddress("So11111111111111111111111111111111111111112")
                .fromTokenAmount(amount)
                .direction(PortfolioSwapTransaction.SwapDirection.TOKEN_TO_SOL)
                .dollarValue(exitValue)
                .build();
    }

    private List<PortfolioSwapTransaction> combineSwaps(
            Map<String, List<PortfolioSwapTransaction>> buySwaps,
            Map<String, List<PortfolioSwapTransaction>> sellSwaps) {
        return Stream.concat(
                buySwaps.values().stream().flatMap(List::stream),
                sellSwaps.values().stream().flatMap(List::stream)
        )
        .filter(Objects::nonNull)
        .sorted(Comparator.comparing(PortfolioSwapTransaction::getBlockTimestampSec))
        .collect(Collectors.toList());
    }
}


//    private PortfolioSwapTransaction findExitPoint(List<OhlcvData> priceData,
//                                                   String tokenAddress,
//                                                   PortfolioSwapTransaction buySwap,
//                                                   double entryPrice,
//                                                   SimulationParams params) {
//
//        if (entryPrice <= 0.0) {
//            log.warn("Invalid entry price: {}", entryPrice);
//            return null;
//        }
//
//        for (OhlcvData candle : priceData) {
//            if (calculatePriceChange(candle.getHigh(), entryPrice) >= params.getTakeProfit())
//                return createSellTransaction(tokenAddress, buySwap, entryPrice, params.getTakeProfit(), candle.getTime());
//
//            if (calculatePriceChange(candle.getLow(), entryPrice) <= -params.getStopLoss())
//                return createSellTransaction(tokenAddress, buySwap, entryPrice, -params.getStopLoss(), candle.getTime());
//        }
//
//        return null;
//    }

//    private PortfolioSwapTransaction createSellTransaction(String tokenAddress, PortfolioSwapTransaction buySwap, double entryPrice, double priceChange, long exitTime) {
//        double exitPrice = entryPrice * (1 + priceChange);
//        double exitValue = exitPrice * buySwap.getToTokenAmount().doubleValue();
//
//        return PortfolioSwapTransaction.builder()
//                .blockTimestampSec(exitTime / 1000)
//                .fromTokenAddress(tokenAddress)
//                .toTokenAddress("So11111111111111111111111111111111111111112")
//                .fromTokenAmount(buySwap.getToTokenAmount())
//                .direction(PortfolioSwapTransaction.SwapDirection.TOKEN_TO_SOL)
//                .dollarValue(exitValue)
//                .build();
//    }

//    private PortfolioSwapTransaction simulateSingleSell(String tokenAddress,
//                                                        PortfolioSwapTransaction buySwap,
//                                                        SimulationParams params) {
//
//        double entryPrice = calculateEntryPrice(buySwap);
//        List<OhlcvData> priceData = fetchPriceData(tokenAddress, buySwap, params.getTimeWindowSeconds());
//
//        return findExitPoint(priceData, tokenAddress, buySwap, entryPrice, params);
//    }
//