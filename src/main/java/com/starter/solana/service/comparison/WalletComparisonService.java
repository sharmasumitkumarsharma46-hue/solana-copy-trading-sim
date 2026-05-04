package com.starter.solana.service.comparison;

import com.starter.solana.service.solscan.response.WalletDefiActivityResponse;
import com.starter.solana.service.solscan.service.WalletDefiActivityService;
import com.starter.solana.service.stats.solscan.SolscanStats;
import com.starter.solana.service.stats.solscan.SolscanStatsCalculator;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class WalletComparisonService {
    private final WalletMatchingService walletMatchingService;
    private final WalletDefiActivityService walletDefiActivityService;
    private final MatchProcessingService matchProcessingService;
    private final SolscanStatsCalculator solscanStatsService;

    public WalletComparisonService(WalletMatchingService walletMatchingService, WalletDefiActivityService walletDefiActivityService, MatchProcessingService matchProcessingService, SolscanStatsCalculator solscanStatsService) {
        this.walletMatchingService = walletMatchingService;
        this.walletDefiActivityService = walletDefiActivityService;
        this.matchProcessingService = matchProcessingService;
        this.solscanStatsService = solscanStatsService;
    }

    public SolscanStats compareWallets(WalletCompareParams params) {
        List<WalletDefiActivityResponse.ActivityData> copyingActivities = walletDefiActivityService.getWalletDefiSwapActivity(params.getCopyingWallet(), params.getFromTimestamp(), params.getToTimestamp());
        List<WalletDefiActivityResponse.ActivityData> copiedActivities = walletDefiActivityService.getWalletDefiSwapActivity(params.getCopiedWallet(), params.getFromTimestamp(), params.getToTimestamp());
        List<PossibleMatchedTransaction> possibleMatchedTransactions = walletMatchingService.matchTransactions(copyingActivities, copiedActivities, params);
        MatchProcessingService.MatchingStats processedMatchesWithStats = matchProcessingService.processMatchedTransactionsWithStats(copyingActivities, possibleMatchedTransactions, params.getMultipleMatchStrategy());

        return solscanStatsService.calculateStats(params.getCopyingWallet(), params.getCopiedWallet(), processedMatchesWithStats, BigDecimal.valueOf(params.getBuyFee()), BigDecimal.valueOf(params.getSellFee()));
    }

}
