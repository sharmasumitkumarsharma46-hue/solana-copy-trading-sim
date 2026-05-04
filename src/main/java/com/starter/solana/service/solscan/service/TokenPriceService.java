package com.starter.solana.service.solscan.service;

import com.starter.solana.service.cache.TokenPriceCache;
import com.starter.solana.service.solscan.SolscanService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;

@Slf4j
@Service
public class TokenPriceService {
    private final TokenPriceCache tokenPriceCache;

    @Value("${solscan.token.sol}")
    private String sol;

    public TokenPriceService(TokenPriceCache tokenPriceCache) {
        this.tokenPriceCache = tokenPriceCache;
    }

    public BigDecimal getSolanaPrice(Long timestamp) {
        return getTokenPrice(sol, timestamp);
    }

    public BigDecimal getTokenPrice(String tokenAddress, Long timestamp) {
        String formattedDate = formatTimestamp(timestamp);
        return tokenPriceCache.getTokenPriceByDate(tokenAddress, formattedDate);
    }

    private String formatTimestamp(Long timestamp) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        return sdf.format(new Date(timestamp * 1000L));
    }
}
