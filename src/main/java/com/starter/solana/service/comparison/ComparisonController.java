package com.starter.solana.service.comparison;

import com.starter.solana.service.stats.solscan.SolscanStats;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/comparison")
public class ComparisonController {

    private final WalletComparisonService walletCompareService;

    public ComparisonController(WalletComparisonService walletCompareService) {
        this.walletCompareService = walletCompareService;
    }

    @GetMapping("/compare-wallets")
    public SolscanStats compareWalletsPnl(@RequestBody WalletCompareParams params) {
        return walletCompareService.compareWallets(params);
    }
}
