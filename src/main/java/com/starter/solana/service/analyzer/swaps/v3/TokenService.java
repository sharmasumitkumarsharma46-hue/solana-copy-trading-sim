package com.starter.solana.service.analyzer.swaps.v3;

import com.starter.solana.service.analyzer.swaps.dto.TokenPair;
import com.starter.solana.service.solscan.response.WalletDefiActivityResponse;
import com.starter.solana.service.solscan.response.TransactionActionsResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TokenService {

    @Value("${solscan.token.sol}")
    private String sol;

    @Value("${solscan.token.wsol}")
    private String wsol;

    public TokenPair fetchTokensFromRoutes(WalletDefiActivityResponse.ActivityData txActivity){
        WalletDefiActivityResponse.RouterInfo routers = txActivity.getRouters();

        if (routers.getToken1().equalsIgnoreCase(sol) || routers.getToken1().equalsIgnoreCase(wsol))
            return TokenPair.builder()
                    .nativeToken(routers.getToken1())
                    .normalToken(routers.getToken2())
                    .build();

        else if (routers.getToken2().equalsIgnoreCase(sol) || routers.getToken2().equalsIgnoreCase(wsol))
            return TokenPair.builder()
                    .nativeToken(routers.getToken2())
                    .normalToken(routers.getToken1())
                    .build();

        else throw new RuntimeException("Invalid token pair: swap does not involve SOL or WSOL");
    }

    public TokenPair fetchTokensFromRoutes(TransactionActionsResponse.Activity txActivity){
        TransactionActionsResponse.ActivityData data = txActivity.getData();

        if (data.getToken1().equalsIgnoreCase(sol) || data.getToken1().equalsIgnoreCase(wsol))
            return TokenPair.builder()
                    .nativeToken(data.getToken1())
                    .normalToken(data.getToken2())
                    .build();

        else if (data.getToken2().equalsIgnoreCase(sol) || data.getToken2().equalsIgnoreCase(wsol))
            return TokenPair.builder()
                    .nativeToken(data.getToken2())
                    .normalToken(data.getToken1())
                    .build();

        else throw new RuntimeException("Invalid token pair: swap does not involve SOL or WSOL");
    }

    public boolean isBuy(WalletDefiActivityResponse.ActivityData txActivity){
        WalletDefiActivityResponse.RouterInfo routers = txActivity.getRouters();

        if (routers.getToken1().equalsIgnoreCase(sol) || routers.getToken1().equalsIgnoreCase(wsol))
            return true;

        else if (routers.getToken2().equalsIgnoreCase(sol) || routers.getToken2().equalsIgnoreCase(wsol))
            return false;

        else throw new RuntimeException("Invalid token pair: swap does not involve SOL or WSOL");
    }

    public boolean isBuy(TransactionActionsResponse.Activity txActivity){
        TransactionActionsResponse.ActivityData data = txActivity.getData();

        if (data.getToken1().equalsIgnoreCase(sol) || data.getToken1().equalsIgnoreCase(wsol))
            return true;

        else if (data.getToken2().equalsIgnoreCase(sol) || data.getToken2().equalsIgnoreCase(wsol))
            return false;

        else throw new RuntimeException("Invalid token pair: swap does not involve SOL or WSOL");
    }
}