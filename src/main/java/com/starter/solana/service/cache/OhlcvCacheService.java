package com.starter.solana.service.cache;

import com.starter.solana.service.scraperV2.gmgn.ohlcv.dto.OhlcvData;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.service.OhlcvResolution;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.service.OhlcvService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OhlcvCacheService {
    private final OhlcvService ohlcvService;
    private final Map<String, List<OhlcvData>> cache = new ConcurrentHashMap<>();

    public OhlcvCacheService(OhlcvService ohlcvService) {
        this.ohlcvService = ohlcvService;
    }

    public List<OhlcvData> getOhlcvData(String tokenAddress, long timestampFrom, long timestampTo, OhlcvResolution resolution) {
        String cacheKey = generateCacheKey(tokenAddress, timestampFrom, timestampTo);
        return cache.computeIfAbsent(cacheKey, k -> ohlcvService.getOhlcvData(tokenAddress, timestampFrom, timestampTo, resolution));
    }

    private String generateCacheKey(String tokenAddress, long timestampFrom, long timestampTo) {
        return String.format("%s_%d_%d", tokenAddress, timestampFrom, timestampTo);
    }

    public void clearCache() {
        cache.clear();
    }
}