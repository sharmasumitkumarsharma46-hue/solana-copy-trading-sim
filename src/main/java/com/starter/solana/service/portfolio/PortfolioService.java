package com.starter.solana.service.portfolio;

import com.starter.solana.service.portfolio.calc.*;
import com.starter.solana.service.portfolio.dto.*;
import com.starter.solana.service.portfolio.mapper.SolscanToPortfolioSwapMapper;
import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import com.starter.solana.service.solscan.response.WalletDefiActivityResponse;
import com.starter.solana.service.solscan.service.WalletDefiActivityService;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class PortfolioService {
    private final WalletDefiActivityService walletDefiActivityService;
    private final SolscanToPortfolioSwapMapper solscanToPortfolioSwapMapper;
    private final TradeStatsCalculator tradeStatsCalculator;
    private final RoiCalculator roiCalculator;
    private final FixedRoiCalculator fixedRoiCalculator;
    private final AvgBuyCalculator avgBuyCalculator;
    private final PnLCalculator pnLCalculator;
    private final StreakStatsCalculator streaksStatsCalculator;
    private final DrawdownCalculator drawdownCalculator;
    private final WinLossCalculator winLossCalculator;
    private final WinRateCalculator winRateCalculator;
    private final MaxProfitCalculator maxProfitCalculator;
    private final AvgOrdersPerDayCalculator avgOrdersPerDayCalculator;
    private final TradingDaysCalculator uniqueTradingDaysCalculator;
    private final FastOrdersCalculator fastOrdersCalculator;
    private final PurchasesBeforeSaleCalculator purchasesBeforeSaleCalculator;

    public PortfolioService(WalletDefiActivityService walletDefiActivityService, SolscanToPortfolioSwapMapper solscanToPortfolioSwapMapper, TradeStatsCalculator tradeStatsCalculator, RoiCalculator roiCalculator, FixedRoiCalculator fixedRoiCalculator, AvgBuyCalculator avgBuyCalculator, PnLCalculator pnLCalculator, StreakStatsCalculator streaksStatsCalculator, DrawdownCalculator drawdownCalculator, WinLossCalculator winLossCalculator, WinRateCalculator winRateCalculator, MaxProfitCalculator maxProfitCalculator, AvgOrdersPerDayCalculator avgOrdersPerDayCalculator, TradingDaysCalculator uniqueTradingDaysCalculator, FastOrdersCalculator fastOrdersCalculator, PurchasesBeforeSaleCalculator purchasesBeforeSaleCalculator) {
        this.walletDefiActivityService = walletDefiActivityService;
        this.solscanToPortfolioSwapMapper = solscanToPortfolioSwapMapper;
        this.tradeStatsCalculator = tradeStatsCalculator;
        this.roiCalculator = roiCalculator;
        this.fixedRoiCalculator = fixedRoiCalculator;
        this.avgBuyCalculator = avgBuyCalculator;
        this.pnLCalculator = pnLCalculator;
        this.streaksStatsCalculator = streaksStatsCalculator;
        this.drawdownCalculator = drawdownCalculator;
        this.winLossCalculator = winLossCalculator;
        this.winRateCalculator = winRateCalculator;
        this.maxProfitCalculator = maxProfitCalculator;
        this.avgOrdersPerDayCalculator = avgOrdersPerDayCalculator;
        this.uniqueTradingDaysCalculator = uniqueTradingDaysCalculator;
        this.fastOrdersCalculator = fastOrdersCalculator;
        this.purchasesBeforeSaleCalculator = purchasesBeforeSaleCalculator;
    }

    public PortfolioStats generateStatsWithMinAmountOfOrders(String walletAddress, Integer minAmountOfOrders) {
        List<WalletDefiActivityResponse.ActivityData> walletDefiSwapActivity = walletDefiActivityService.getWalletDefiSwapActivity(walletAddress, minAmountOfOrders);
        return generateReport(walletAddress, walletDefiSwapActivity);
    }

    public PortfolioStats generateStatsForTxsFromTimestamp(String walletAddress, long timestampFrom, long timestampTo) {
        List<WalletDefiActivityResponse.ActivityData> walletDefiSwapActivity = walletDefiActivityService.getWalletDefiSwapActivity(walletAddress, timestampFrom, timestampTo);
        return generateReport(walletAddress, walletDefiSwapActivity);
    }

    private PortfolioStats generateReport(String walletAddress, List<WalletDefiActivityResponse.ActivityData> walletDefiSwapActivity) {
        List<PortfolioSwapTransaction> swaps = walletDefiSwapActivity.stream()
                .map(solscanToPortfolioSwapMapper::map)
                .filter(Objects::nonNull)
                .filter(swap -> swap.getDirection() != PortfolioSwapTransaction.SwapDirection.TOKEN_TO_TOKEN)
                .sorted(Comparator.comparing(PortfolioSwapTransaction::getBlockTimestampSec))
                .toList();

        Map<String, List<PortfolioSwapTransaction>> groupedAllSwapsByToken = SwapGroupingService.groupAllSwapsByToken(swaps);

        int filteredOrders = walletDefiSwapActivity.size() - swaps.size();

        return generatePortfolioStats(walletAddress, filteredOrders, swaps, groupedAllSwapsByToken);
    }

    public PortfolioStats generatePortfolioStats(String walletAddress, int filteredOrders, List<PortfolioSwapTransaction> swaps, Map<String, List<PortfolioSwapTransaction>> groupedAllSwapsByToken) {
        List<Double> pnl = pnLCalculator.calculatePnLList(groupedAllSwapsByToken);

        int totalOrders = swaps.size();
        TradeStats tradeStats = tradeStatsCalculator.calculateTradeStats(groupedAllSwapsByToken);
        double netProfit = roiCalculator.calculateNetProfit(swaps);
        double roiPercentage = roiCalculator.calculateRoi(swaps) * 100;
        double fixedRoiPercentage = fixedRoiCalculator.calculateFixedRoi(groupedAllSwapsByToken) * 100;
        double avgBuyAmount = avgBuyCalculator.calculateAverageBuy(swaps);
        StreaksStats streaksStats = streaksStatsCalculator.findLongestStreaks(pnl);
        DrawdownStats drawdownStats = drawdownCalculator.calculateDrawdown(pnl);
        WinLossStats winLossStats = winLossCalculator.findWinLossStats(pnl);
        double maxProfit = maxProfitCalculator.calculateMaxProfit(pnl);
        double winRate = winRateCalculator.calculateWinRate(pnl);
        double averageOrdersPerDay = avgOrdersPerDayCalculator.calculateAverageOrdersPerDay(swaps);
        int tradingDays = uniqueTradingDaysCalculator.calculateUniqueTradingDays(swaps);
        int fastOrders = fastOrdersCalculator.calculateFastOrders(groupedAllSwapsByToken);
        PurchasesBeforeSaleMetrics calculate = purchasesBeforeSaleCalculator.calculate(groupedAllSwapsByToken);

        return PortfolioStats.builder()
                .walletAddress(walletAddress)
                .totalOrders(totalOrders)
                .filteredOrders(filteredOrders)
                .totalTrades(tradeStats.totalTrades())
                .winTrades(tradeStats.winTrades())
                .lossTrades(tradeStats.lossTrades())
                .netProfit(netProfit)
                .roi(roiPercentage)
                .fixedRoi(fixedRoiPercentage)
                .averageBuyAmount(avgBuyAmount)
                .longestPositiveStreak(streaksStats.longestPositive())
                .longestNegativeStreak(streaksStats.longestNegative())
                .maxProfit(maxProfit)
                .maxDrawdown(drawdownStats.maxDrawdown())
                .averageWin(winLossStats.averageWin())
                .averageLoss(winLossStats.averageLoss())
                .medianWin(winLossStats.medianWin())
                .medianLoss(winLossStats.medianLoss())
                .winRate(winRate)
                .uniqueTradingDays(tradingDays)
                .averageOrdersPerDay(averageOrdersPerDay)
                .fastOrders(fastOrders)
                .averagePurchasesBeforeSale(calculate.averagePurchasesBeforeSale())
                .maxPurchasesBeforeSale(calculate.maxPurchasesBeforeSale())
                .build();
    }

}