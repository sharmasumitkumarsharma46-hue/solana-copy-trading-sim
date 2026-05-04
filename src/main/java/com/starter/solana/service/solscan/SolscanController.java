package com.starter.solana.service.solscan;

import com.starter.solana.service.analyzer.swaps.dto.SwapMetrics;
import com.starter.solana.service.analyzer.swaps.v3.AccSummarizerService;
import com.starter.solana.service.analyzer.swaps.v3.SwapMetricsService;
import com.starter.solana.service.solscan.service.TokenDefiActivityService;
import com.starter.solana.service.solscan.response.TokenDefiActivityResponse;
import com.starter.solana.service.solscan.response.WalletTokenAccountsResponse;
import com.starter.solana.service.solscan.util.WalletHoldingFormatter;
import com.starter.solana.service.solscan.service.WalletHoldingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/solscan")
public class SolscanController {
    private final AccSummarizerService accSummarizerService;
    private final SwapMetricsService swapMetricsService;
    private final TokenDefiActivityService tokenDefiActivityService;
    private final WalletHoldingService walletHoldingService;

    public SolscanController(AccSummarizerService accSummarizerService, SwapMetricsService swapMetricsService, TokenDefiActivityService tokenDefiActivityService, WalletHoldingService walletHoldingService) {
        this.accSummarizerService = accSummarizerService;
        this.swapMetricsService = swapMetricsService;
        this.tokenDefiActivityService = tokenDefiActivityService;
        this.walletHoldingService = walletHoldingService;
    }

    @GetMapping("/sol-balances")
    public String checkSolAccountBalances(@RequestBody List<String> wallets) {
        return accSummarizerService.solWalletBalances(wallets);
    }

    @GetMapping("/token-balances")
    public String checkTokenAccountBalances(@RequestBody List<String> wallets, @RequestParam String tokenAddress) {
        return accSummarizerService.tokenWalletBalances(wallets, tokenAddress);
    }

    @GetMapping("/get-tx-details")
    public SwapMetrics getTxDetails(@RequestParam String txHash) {
        return swapMetricsService.processTransaction(txHash);
    }

    @GetMapping("/token-trading-wallets")
    public List<String> getTokenTradingWallets(@RequestParam String tokenAddress, @RequestParam long timestampFrom, @RequestParam long timestampTo) {
        List<TokenDefiActivityResponse.ActivityData> tokenDefiSwapActivity = tokenDefiActivityService.getTokenDefiSwapActivity(tokenAddress, timestampFrom, timestampTo);
        return tokenDefiSwapActivity.stream()
                .map(TokenDefiActivityResponse.ActivityData::getFrom_address)
                .distinct()
                .toList();
    }

    @GetMapping("/wallet-holding-tokens")
    public ResponseEntity<String> getWalletHoldingTokens(@RequestBody List<String> walletAddresses) {
        List<List<WalletTokenAccountsResponse.TokenData>> walletHoldingTokens = walletHoldingService.getWalletHoldingTokens(walletAddresses);
        return ResponseEntity.ok(WalletHoldingFormatter.formatWalletHoldings(walletAddresses, walletHoldingTokens));
    }



}
