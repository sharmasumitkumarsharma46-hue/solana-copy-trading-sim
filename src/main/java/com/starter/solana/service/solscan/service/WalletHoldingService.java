package com.starter.solana.service.solscan.service;

import com.starter.solana.service.solscan.SolscanService;
import com.starter.solana.service.solscan.params.WalletTokenAccountsParams;
import com.starter.solana.service.solscan.response.WalletTokenAccountsResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@Slf4j
public class WalletHoldingService {
    private final SolscanService solscanService;

    public WalletHoldingService(SolscanService solscanService) {
        this.solscanService = solscanService;
    }

    public List<List<WalletTokenAccountsResponse.TokenData>> getWalletHoldingTokens(List<String> walletAddresses) {
        return walletAddresses.stream()
                .map(this::getTokensForWallet)
                .toList();
    }

    private List<WalletTokenAccountsResponse.TokenData> getTokensForWallet(String walletAddress) {
        WalletTokenAccountsParams params = createParams(walletAddress);
        return fetchTokenAccounts(params);
    }

    private WalletTokenAccountsParams createParams(String walletAddress) {
        return WalletTokenAccountsParams.builder()
                .address(walletAddress)
                .type(WalletTokenAccountsParams.TokenType.TOKEN)
                .page(1)
                .pageSize(WalletTokenAccountsParams.PageSize.FORTY)
                .hideZero(true)
                .build();
    }

    private List<WalletTokenAccountsResponse.TokenData> fetchTokenAccounts(WalletTokenAccountsParams params) {
        try {
            WalletTokenAccountsResponse response = solscanService.getWalletTokenAccounts(params);
            return response.getData();
        } catch (Exception e) {
            log.error("Error fetching token accounts for wallet: {}", params.getAddress(), e);
            return Collections.emptyList();
        }
    }
}
