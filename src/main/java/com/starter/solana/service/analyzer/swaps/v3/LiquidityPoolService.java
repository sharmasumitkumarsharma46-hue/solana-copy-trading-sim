package com.starter.solana.service.analyzer.swaps.v3;

import com.starter.solana.service.analyzer.swaps.dto.PoolBalanceChanges;
import com.starter.solana.service.analyzer.swaps.dto.TokenPair;
import com.starter.solana.service.solscan.SolscanService;
import com.starter.solana.service.solscan.params.TokenMarketParams;
import com.starter.solana.service.solscan.response.TokenMarketInfoResponse;
import com.starter.solana.service.solscan.response.TokenMarketResponse;
import com.starter.solana.service.solscan.response.TransactionDetailsResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Slf4j
public class LiquidityPoolService {
    private final SolscanService solscanService;

    @Value("${solscan.token.sol}")
    private String sol;
    @Value("${solscan.token.wsol}")
    private String wsol;

    public LiquidityPoolService(SolscanService solscanService) {
        this.solscanService = solscanService;
    }

    public String findTradedLiquidityPool(TokenPair tokenPair, TransactionDetailsResponse.TransactionData txDetailsData) {
        TokenMarketParams params = TokenMarketParams.builder()
                .token(List.of(tokenPair.getNativeToken(), tokenPair.getNormalToken()))
                .build();

        List<TokenMarketResponse.MarketData> markets = solscanService.getTokenMarkets(params).getData();

        Set<String> txAddresses = getTxAddresses(txDetailsData);

        return markets.stream()
                .filter(market -> txAddresses.contains(market.getPoolId()))
                .findFirst()
                .map(TokenMarketResponse.MarketData::getPoolId)
                .orElseThrow(() -> new RuntimeException("No liquidity pool found"));
    }

    private Set<String> getTxAddresses(TransactionDetailsResponse.TransactionData txData) {
        Set<String> addresses = txData.getSolBalChange().stream()
                .map(TransactionDetailsResponse.SolBalanceChange::getAddress)
                .collect(Collectors.toSet());

        addresses.addAll(txData.getTokenBalChange().stream()
                .map(TransactionDetailsResponse.TokenBalanceChange::getAddress)
                .collect(Collectors.toSet()));

        return addresses;
    }

    public PoolBalanceChanges extractPoolBalances(TransactionDetailsResponse txDetails, String liquidityPool) {
        TokenMarketInfoResponse tokenMarketInfo = solscanService.getTokenMarketInfo(liquidityPool);
        TokenAccounts accounts = findAccounts(tokenMarketInfo);


        var solBalChange = findLiquidityPoolSolBalance(txDetails, accounts.getSolAccount());
        var tokenBalChange = findLiquidityPoolTokenBalance(txDetails, accounts.getTokenAccount());

        return convertToPoolBalances(solBalChange, tokenBalChange);
    }

    private TokenAccounts findAccounts(TokenMarketInfoResponse tokenMarketInfo){
        String token1 = tokenMarketInfo.getData().getToken1();
        String token2 = tokenMarketInfo.getData().getToken2();

        if (token1.equalsIgnoreCase(sol) || token1.equalsIgnoreCase(wsol))
            return TokenAccounts.builder()
                    .solAccount(tokenMarketInfo.getData().getToken1_account())
                    .tokenAccount(tokenMarketInfo.getData().getToken2_account())
                    .build();
        else if (token2.equalsIgnoreCase(sol) || token2.equalsIgnoreCase(wsol))
            return TokenAccounts.builder()
                    .solAccount(tokenMarketInfo.getData().getToken2_account())
                    .tokenAccount(tokenMarketInfo.getData().getToken1_account())
                    .build();
        else
            throw new RuntimeException("No SOL account found in liquidity pool");
    }

    @Data
    @Builder
    @AllArgsConstructor
    private static class TokenAccounts {
        private final String solAccount;
        private final String tokenAccount;
    }


    private PoolBalanceChanges convertToPoolBalances(TransactionDetailsResponse.SolBalanceChange solBalChange, TransactionDetailsResponse.TokenBalanceChange tokenBalChange) {
        return PoolBalanceChanges.builder()
                .preSol(new BigDecimal(solBalChange.getPreBalance()))
                .postSol(new BigDecimal(solBalChange.getPostBalance()))
                .solChange(new BigDecimal(solBalChange.getChangeAmount()))
                .preToken(new BigDecimal(tokenBalChange.getPreBalance()))
                .postToken(new BigDecimal(tokenBalChange.getPostBalance()))
                .tokenChange(new BigDecimal(tokenBalChange.getChangeAmount()))
                .tokenDecimals(tokenBalChange.getDecimals())
                .build();
    }

    private TransactionDetailsResponse.SolBalanceChange findLiquidityPoolSolBalance(
            TransactionDetailsResponse txDetails, String accountAddress) {
        return txDetails.getData().getSolBalChange().stream()
                .filter(solBalanceChange -> solBalanceChange.getAddress().equalsIgnoreCase(accountAddress))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No SOL balance change found"));
    }

    private TransactionDetailsResponse.TokenBalanceChange findLiquidityPoolTokenBalance(
            TransactionDetailsResponse txDetails, String accountAddress) {
        return txDetails.getData().getTokenBalChange().stream()
                .filter(tokenBalanceChange -> tokenBalanceChange.getAddress().equalsIgnoreCase(accountAddress))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No token balance change found"));
    }


}