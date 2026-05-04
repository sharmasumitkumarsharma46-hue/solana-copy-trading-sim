package com.starter.solana.service.portfolio;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class PortfolioServiceTest {

    @Autowired
    PortfolioService portfolioService;

    @Test
    void generateReportWithMaxAmountOfRequests() {
//        String walletAddress = "H4g9p6t4CEAwGhv1jnQfytnT8MfsSz4NkjtjrEYCH9is";
        String walletAddress = "348kptDq4NFrzEtcfNwFUKSVc1pWc89uNhd4GKS3wr6J";
        int minAmountOfOrders = 300;
        PortfolioStats portfolioStats = portfolioService.generateStatsWithMinAmountOfOrders(walletAddress, minAmountOfOrders);
        System.out.println(portfolioStats);
    }

    @Test
    void generateReportWithMaxAmountOfRequestsMass() {
        List<String> wallets = List.of(
                "FbHcS1GZg55KEzdaCxVV6szEh9f4PmZkQ7EYBHbWnbiT",
                "CzAgxHZmXCSeFnJUKWrurZZmBv3Wwt3TGTswadeJw6QB",
                "BedE3gPSLpeEWSGofD3BgGHZdP9CE5QqNLWG9omaAD4Z",
                "BU6PzaKtk27vb68Dzj1MmLYK41pahh2kMHFEfh5H6gDJ",
                "6dHTbvsqCdRdxqE6HeYckqmg5geGtEBPHmSLdQomoVif",
                "58mBvU4cja5PhmQynAQQN6X8f2TY8bS2soAaPLAPp8p6",
                "6hMWoYNActENqNihcoc4vgUeo32z7Qmug8M3Dnk7hFHZ",
                "4WJZrZiLw7cV2UP47tzmAs7MH3cuqxcbdEw3fgZchsxK",
                "4GEt5ebzJYjCknavuLLW2ZF9dMZvSiTavQd65rP6bKwH",
                "8ir2i5c1Me4EMUoLRHYEwaGVG2eqme2a8CGMm1GzFK34",
                "BqfnnwkQNwi7kZL5vMP6WMfJi8jWUcUmGp3JHDHRzy94",
                "FaHNuhyKUJBAESECEetpQGFommqrSFieXUBmRQwDwspq",
                "Fevb7Py5Gu4TpN2MMF1DB31H4gS9FMSwPHNFkowa9mfi"
        );

        for (String wallet : wallets) {
            int maxAmountOfRequests = 5;
            PortfolioStats portfolioStats = portfolioService.generateStatsWithMinAmountOfOrders(wallet, maxAmountOfRequests);
            System.out.println(portfolioStats);
        }

    }

}