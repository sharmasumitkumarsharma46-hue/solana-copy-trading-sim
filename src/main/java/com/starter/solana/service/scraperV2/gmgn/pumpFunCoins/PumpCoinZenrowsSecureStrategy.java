package com.starter.solana.service.scraperV2.gmgn.pumpFunCoins;


import com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.dto.PairData;
import com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.dto.PumpCoinResponse;
import com.starter.solana.service.scraperV2.strategy.ScrapingStrategy;
import com.starter.solana.service.scraperV2.zenrows.ZenRowsService;
import com.starter.solana.service.scraperV2.zenrows.ZenRowsUrlBuilder;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public class PumpCoinZenrowsSecureStrategy implements ScrapingStrategy<PairData, PumpCoinDataFilterCriteria> {
    private final PumpCoinProcessor processor;

    public PumpCoinZenrowsSecureStrategy(PumpCoinProcessor processor) {
        this.processor = processor;
    }

    @Override
    public List<PairData> scrape(String url, PumpCoinDataFilterCriteria criteria) {
        ZenRowsUrlBuilder builder = new ZenRowsUrlBuilder()
                .withTarget(url)
                .withJsRender(false)
                .withPremiumProxies(true);

        String sourceCode = ZenRowsService.takeSourceCode(builder);

        PumpCoinResponse response = processor.parseResponse(sourceCode);
        List<PairData> data = processor.extractData(response);
        return processor.filterData(data, criteria);
    }
}