package com.starter.solana.service.helius;

import com.starter.solana.service.helius.dto.HeliusSwapTransaction;
import com.starter.solana.service.portfolio.mapper.HeliusToPortfolioSwapMapper;
import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class HeliusSwapServiceTest {

    @Autowired
    HeliusSwapService heliusSwapService;

    @Autowired
    HeliusToPortfolioSwapMapper heliusToPortfolioSwapMapper;

    @Test
    void getTransactions() {
//        String walletAddress = "H4g9p6t4CEAwGhv1jnQfytnT8MfsSz4NkjtjrEYCH9is";
        String walletAddress = "JAj9o8sVfXMKE5kWqYt5kdYadejtwnBak21Vw5P2yqcQ";
//        String walletAddress = "7UUajPK3MTigd3QTDop3gy5DvQz289KC53gW4mfE1qNe";
        String tokenAddress = "2ZienbepmzYWZJChoMohN2Stnd6RgHXf2NjF3sd8pump";
        List<HeliusSwapTransaction> swaps = heliusSwapService.getSwapsMinimum(walletAddress, 100);

        swaps.forEach(heliusSwapTransaction -> {
            PortfolioSwapTransaction map = heliusToPortfolioSwapMapper.map(heliusSwapTransaction);
            System.out.println("");
        });

        System.out.println("Response: " + swaps);
    }
}