package com.starter.solana.service.trading.service;

import com.starter.solana.service.trading.model.TradeProfile;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class TradeServiceTest {

    @Autowired
    TradeService tradeService;

    @Test
    void findBestStrategies() {
        String walletAddress = "H4g9p6t4CEAwGhv1jnQfytnT8MfsSz4NkjtjrEYCH9is";
        int limit = 100;
        List<TradeProfile> bestStrategies = tradeService.findBestStrategies(walletAddress, limit);
        System.out.println(bestStrategies);
        System.out.println("wait");
    }
}