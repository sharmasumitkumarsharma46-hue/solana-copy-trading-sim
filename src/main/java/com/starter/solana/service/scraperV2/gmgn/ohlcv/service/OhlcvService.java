package com.starter.solana.service.scraperV2.gmgn.ohlcv.service;

import com.starter.solana.service.scraperV2.ScrapingFacade;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.OhlcvDataFilterCriteria;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.dto.OhlcvData;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OhlcvService {
    private static final String BASE_URL = "https://gmgn.ai/api/v1/token_kline/sol/%s?resolution=%s&from=%d&to=%d";
    private final ScrapingFacade<OhlcvData, OhlcvDataFilterCriteria> ohlcvFacade;

    public OhlcvService(ScrapingFacade<OhlcvData, OhlcvDataFilterCriteria> ohlcvFacade) {
        this.ohlcvFacade = ohlcvFacade;
    }

    public List<OhlcvData> getOhlcvData(String tokenAddress, long timestampFrom, long timestampTo, OhlcvResolution resolution) {
        validateInput(tokenAddress, timestampFrom, timestampTo);

        String url = String.format(BASE_URL,
                tokenAddress,
                resolution.getValue(),
                timestampFrom,
                timestampTo
        );

        return ohlcvFacade.scrapeData(url, OhlcvDataFilterCriteria.builder().build());
    }

    private void validateInput(String tokenAddress, long timestampFrom, long timestampTo) {
        if (tokenAddress == null || tokenAddress.trim().isEmpty()) {
            throw new IllegalArgumentException("Token address cannot be null or empty");
        }
        if (timestampFrom >= timestampTo) {
            throw new IllegalArgumentException("From timestamp must be before to timestamp");
        }
        if (timestampFrom < 0) {
            throw new IllegalArgumentException("Timestamps cannot be negative");
        }
    }

}
