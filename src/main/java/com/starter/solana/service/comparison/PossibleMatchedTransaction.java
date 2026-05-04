package com.starter.solana.service.comparison;

import com.starter.solana.service.solscan.response.WalletDefiActivityResponse;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class PossibleMatchedTransaction {
    private WalletDefiActivityResponse.ActivityData copyingActivity;
    private List<WalletDefiActivityResponse.ActivityData> copiedActivity;

    public int getMatchCount() {
        return copiedActivity.size();
    }

    public boolean hasMultipleMatches() {
        return copiedActivity.size() > 1;
    }

    public WalletDefiActivityResponse.ActivityData getFirstMatch() {
        return copiedActivity.isEmpty() ? null : copiedActivity.getFirst();
    }
}