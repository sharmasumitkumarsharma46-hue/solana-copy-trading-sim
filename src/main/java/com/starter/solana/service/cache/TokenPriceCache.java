package com.starter.solana.service.cache;

import com.starter.solana.service.solscan.SolscanService;
import com.starter.solana.service.solscan.params.TokenHistoricalPriceParams;
import com.starter.solana.service.solscan.response.TokenHistoricalPriceResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
public class TokenPriceCache {
    private final SolscanService solscanService;

    public TokenPriceCache(SolscanService solscanService) {
        this.solscanService = solscanService;
    }

    @Cacheable(value = "token-daily-prices", key = "#tokenAddress + ':' + #formattedDate")
    public BigDecimal getTokenPriceByDate(String tokenAddress, String formattedDate) {
        log.info("Cache miss for token: {} and date: {}", tokenAddress, formattedDate);
        TokenHistoricalPriceParams params = TokenHistoricalPriceParams.builder()
                .address(tokenAddress)
                .time(List.of(formattedDate))
                .build();

        TokenHistoricalPriceResponse response = solscanService.getTokenHistoricalPrice(params);

        if (response.getData() == null || response.getData().isEmpty()) {
            return BigDecimal.ZERO;
        }

        return response.getData().getFirst().getPrice();
    }
}
