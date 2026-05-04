package com.starter.solana.service.scraperV2.gmgn.ohlcv;

import com.starter.solana.service.scraperV2.gmgn.ohlcv.dto.OhlcvData;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.dto.OhlcvResponse;
import com.starter.solana.service.scraperV2.strategy.ScrapingStrategy;
import com.starter.solana.service.scraperV2.zenrows.ZenRowsService;
import com.starter.solana.service.scraperV2.zenrows.ZenRowsUrlBuilder;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public class OhlcvZenrowsSecureStrategy implements ScrapingStrategy<OhlcvData, OhlcvDataFilterCriteria> {
    private final OhlcvProcessor processor;

    public OhlcvZenrowsSecureStrategy(OhlcvProcessor processor) {
        this.processor = processor;
    }

    @Override
    public List<OhlcvData> scrape(String url, OhlcvDataFilterCriteria criteria) {
        ZenRowsUrlBuilder builder = new ZenRowsUrlBuilder()
                .withTarget(url)
                .withJsRender(false)
                .withPremiumProxies(true);

        String sourceCode = ZenRowsService.takeSourceCode(builder);

        OhlcvResponse response = processor.parseResponse(sourceCode);
        return processor.extractData(response);
    }
}