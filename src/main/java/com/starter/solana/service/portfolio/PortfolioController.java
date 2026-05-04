package com.starter.solana.service.portfolio;

import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/portfolio")
public class PortfolioController {
    private final PortfolioService portfolioService;

    public PortfolioController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @PostMapping("/stats/order-limit")
    public PortfolioStats analyzeWalletWithMinTransactions(@RequestParam String walletAddress, @RequestParam Integer orderLimit) {
        return portfolioService.generateStatsWithMinAmountOfOrders(walletAddress, orderLimit);
    }

    @PostMapping("/stats/last-hour")
    public PortfolioStats analyzeWalletActivityFromLastHour(@RequestParam String walletAddress) {
        long currentTimestamp = Instant.now().getEpochSecond();
        long hourAgoTimestamp = currentTimestamp - 3600;
        return portfolioService.generateStatsForTxsFromTimestamp(walletAddress, hourAgoTimestamp, currentTimestamp);
    }


}
