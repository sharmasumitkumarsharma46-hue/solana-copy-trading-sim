package com.starter.solana.service.comparison;

import com.starter.solana.service.solscan.response.WalletDefiActivityResponse;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class MatchedTransaction {
    private WalletDefiActivityResponse.ActivityData copyingActivity;
    private WalletDefiActivityResponse.ActivityData copiedActivity;
}