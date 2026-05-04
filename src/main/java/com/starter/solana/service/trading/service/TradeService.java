package com.starter.solana.service.trading.service;

import com.starter.solana.service.portfolio.SwapGroupingService;
import com.starter.solana.service.portfolio.mapper.SolscanToPortfolioSwapMapper;
import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import com.starter.solana.service.solscan.response.WalletDefiActivityResponse;
import com.starter.solana.service.solscan.service.WalletDefiActivityService;
import com.starter.solana.service.trading.model.Trade;
import com.starter.solana.service.trading.model.TradeProfile;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class TradeService {
    private final WalletDefiActivityService walletDefiActivityService;
    private final SolscanToPortfolioSwapMapper solscanToPortfolioSwapMapper;
    private final TradeAnalyzer tradeAnalyzer;
    private final TradeProfileAnalyzer tradeProfileAnalyzer;

    public TradeService(WalletDefiActivityService walletDefiActivityService, SolscanToPortfolioSwapMapper solscanToPortfolioSwapMapper, TradeAnalyzer tradeAnalyzer, TradeProfileAnalyzer tradeProfileAnalyzer) {
        this.walletDefiActivityService = walletDefiActivityService;
        this.solscanToPortfolioSwapMapper = solscanToPortfolioSwapMapper;
        this.tradeAnalyzer = tradeAnalyzer;
        this.tradeProfileAnalyzer = tradeProfileAnalyzer;
    }

    public List<TradeProfile> findBestStrategies(String walletAddress, int limit) {
        List<WalletDefiActivityResponse.ActivityData> walletDefiSwapActivity = walletDefiActivityService.getWalletDefiSwapActivity(walletAddress, limit);

        List<PortfolioSwapTransaction> swaps = walletDefiSwapActivity.stream()
                .map(solscanToPortfolioSwapMapper::map)
                .filter(Objects::nonNull)
                .filter(swap -> swap.getDirection() != PortfolioSwapTransaction.SwapDirection.TOKEN_TO_TOKEN)
                .sorted(Comparator.comparing(PortfolioSwapTransaction::getBlockTimestampSec))
                .toList();

        Map<String, List<PortfolioSwapTransaction>> groupedAllSwapsByToken = SwapGroupingService.groupAllSwapsByToken(swaps);

        List<Trade> trades = tradeAnalyzer.identifyTrades(groupedAllSwapsByToken);

        return tradeProfileAnalyzer.analyzeTradeProfiles(trades);
    }

}
