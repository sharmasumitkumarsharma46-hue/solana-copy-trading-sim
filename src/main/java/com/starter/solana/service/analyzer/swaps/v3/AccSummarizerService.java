package com.starter.solana.service.analyzer.swaps.v3;

import com.starter.solana.service.solscan.SolscanService;
import com.starter.solana.service.solscan.params.WalletTokenAccountsParams;
import com.starter.solana.service.solscan.response.WalletTokenAccountsResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;

@Service
public class AccSummarizerService {

    private final SolscanService solscanService;

    public AccSummarizerService(SolscanService solscanService) {
        this.solscanService = solscanService;
    }

    public String solWalletBalances(List<String> walletAddresses) {
        StringBuilder result = new StringBuilder();
        double totalBalance = 0.0;

        for (String address : walletAddresses) {
            double balance = getAccSolanaBalance(address);
            totalBalance += balance;
            result.append(String.format("Address: %s - Balance: %.9f SOL%n", address, balance));
        }

        result.append(String.format("%nTotal Balance: %.9f SOL", totalBalance));
        return result.toString();
    }

    public double getAccSolanaBalance(String walletAddress) {
        try {
            BigInteger lamports = solscanService.getAccDetails(walletAddress).getData().getLamports();
            if (lamports == null)
                return 0.0;

            BigDecimal solBalance = new BigDecimal(lamports).divide(BigDecimal.TEN.pow(9), 16, RoundingMode.HALF_UP);
            return solBalance.doubleValue();
        }
        catch (Exception e) {
            throw new RuntimeException("Failed to get account balance for " + walletAddress, e);
        }
    }

    public String tokenWalletBalances(List<String> walletAddresses, String token) {
        StringBuilder result = new StringBuilder();
        double totalBalance = 0.0;

        for (String address : walletAddresses) {
            double balance = getAccTokenBalance(address, token);
            totalBalance += balance;
            result.append(String.format("Address: %s - Balance: %.9f %n", address, balance));
        }

        result.append(String.format("%nTotal Balance: %.9f ", totalBalance));
        return result.toString();
    }


    public double getAccTokenBalance(String walletAddress, String tokenAddress) {
        try {
            WalletTokenAccountsParams params = WalletTokenAccountsParams.builder()
                    .address(walletAddress)
                    .type(WalletTokenAccountsParams.TokenType.TOKEN)
                    .page(1)
                    .pageSize(WalletTokenAccountsParams.PageSize.FORTY)
                    .hideZero(false)
                    .build();

            WalletTokenAccountsResponse walletTokenAccounts = solscanService.getWalletTokenAccounts(params);
            List<WalletTokenAccountsResponse.TokenData> data = walletTokenAccounts.getData();

            BigDecimal amount = data.stream()
                    .filter(d -> d.getToken_address().equalsIgnoreCase(tokenAddress))
                    .findFirst()
                    .map(s -> new BigDecimal(s.getAmount()).divide(BigDecimal.TEN.pow(s.getToken_decimals()), 16, RoundingMode.HALF_UP))
                    .orElse(BigDecimal.ZERO);

            return amount.doubleValue();
        }
        catch (Exception e) {
            throw new RuntimeException("Failed to get account balance for " + walletAddress, e);
        }
    }
}