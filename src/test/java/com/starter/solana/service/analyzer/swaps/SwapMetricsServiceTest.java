package com.starter.solana.service.analyzer.swaps;

import com.starter.solana.service.analyzer.swaps.dto.SwapMetrics;
import com.starter.solana.service.analyzer.swaps.v3.SwapMetricsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class SwapMetricsServiceTest {

    @Autowired
    SwapMetricsService swapMetricsService;

    @Test
    void getTxsDetails() {
        String walletAddress = "H4g9p6t4CEAwGhv1jnQfytnT8MfsSz4NkjtjrEYCH9is";
//        String walletAddress = "JAj9o8sVfXMKE5kWqYt5kdYadejtwnBak21Vw5P2yqcQ";
        List<SwapMetrics> txsDetails = swapMetricsService.getTxsDetails(walletAddress, 100);
        System.out.println("");
        System.out.println(txsDetails);
    }
}