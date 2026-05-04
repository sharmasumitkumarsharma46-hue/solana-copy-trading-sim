package com.starter.solana.service.comparison;

import com.starter.solana.service.solscan.response.WalletDefiActivityResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class MatchProcessingService {

    @Data
    @AllArgsConstructor
    public static class MatchingStats {
        private int totalCopyingTransactions;
        private int matchedTransactions;
        private int unmatchedTransactions;
        private int multipleMatches;
        private int ignoredMultipleMatches;
        private List<MatchedTransaction> processedMatches;
    }

    public MatchingStats processMatchedTransactionsWithStats(
            List<WalletDefiActivityResponse.ActivityData> allCopyingTransactions,
            List<PossibleMatchedTransaction> possibleMatches,
            MultipleMatchStrategy strategy) {

        if (strategy == null)
            strategy = MultipleMatchStrategy.USE_FIRST;

        int totalTransactions = allCopyingTransactions.size();
        int multipleMatches = (int) possibleMatches.stream()
                .filter(PossibleMatchedTransaction::hasMultipleMatches)
                .count();

        List<MatchedTransaction> processedMatches = processMatchedTransactions(possibleMatches, strategy);

        int matchedCount = processedMatches.size();

        MultipleMatchStrategy finalStrategy = strategy;

        int ignoredMultipleMatches = (int) possibleMatches.stream()
                .filter(PossibleMatchedTransaction::hasMultipleMatches)
                .filter(match -> finalStrategy == MultipleMatchStrategy.IGNORE)
                .count();

        return new MatchingStats(
                totalTransactions,
                matchedCount,
                totalTransactions - matchedCount,
                multipleMatches,
                ignoredMultipleMatches,
                processedMatches
        );
    }


    public List<MatchedTransaction> processMatchedTransactions(List<PossibleMatchedTransaction> possibleMatches, MultipleMatchStrategy strategy) {
        if (strategy == null)
            strategy = MultipleMatchStrategy.USE_FIRST;

        MultipleMatchStrategy finalStrategy = strategy;

        return possibleMatches.stream()
                .map(match -> processMatch(match, finalStrategy))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    private MatchedTransaction processMatch(PossibleMatchedTransaction match, MultipleMatchStrategy strategy) {
        if (match.getCopiedActivity().isEmpty()) {
            return null;
        }

        if (!match.hasMultipleMatches()) {
            return new MatchedTransaction(match.getCopyingActivity(), match.getFirstMatch());
        }

        return switch (strategy) {
            case IGNORE -> null;
            case USE_FIRST -> new MatchedTransaction(
                    match.getCopyingActivity(),
                    match.getFirstMatch()
            );
            case USE_CLOSEST -> new MatchedTransaction(
                    match.getCopyingActivity(),
                    findClosestMatch(match)
            );
            case REQUIRE_SINGLE -> {
                throw new IllegalStateException(
                        "Multiple matches found for transaction " +
                                match.getCopyingActivity().getTrans_id() +
                                " when REQUIRE_SINGLE strategy was specified"
                );
            }
        };
    }

    private WalletDefiActivityResponse.ActivityData findClosestMatch(PossibleMatchedTransaction match) {
        return match.getCopiedActivity().stream()
                .min(Comparator.comparingLong(activity -> Math.abs(activity.getBlock_time() - match.getCopyingActivity().getBlock_time())))
                .orElseThrow();
    }


}