package com.starter.solana.service.scraperV2.gmgn.topTraders;


import com.starter.solana.service.scraperV2.gmgn.topTraders.dto.TopTraderData;
import com.starter.solana.service.scraperV2.gmgn.topTraders.dto.TopTraderResponse;
import com.starter.solana.service.scraperV2.strategy.ScrapingStrategy;
import com.starter.solana.service.scraperV2.zenrows.ZenRowsService;
import com.starter.solana.service.scraperV2.zenrows.ZenRowsUrlBuilder;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public class TopTraderZenrowsSecureStrategy implements ScrapingStrategy<TopTraderData, TopTraderDataFilterCriteria> {
    private final TopTraderProcessor processor;

    public TopTraderZenrowsSecureStrategy(TopTraderProcessor processor) {
        this.processor = processor;
    }

    @Override
    public List<TopTraderData> scrape(String url, TopTraderDataFilterCriteria criteria) {
        ZenRowsUrlBuilder builder = new ZenRowsUrlBuilder()
                .withTarget(url)
                .withJsRender(false)
                .withPremiumProxies(true);

        String sourceCode = ZenRowsService.takeSourceCode(builder);

        TopTraderResponse response = processor.parseResponse(sourceCode);
        List<TopTraderData> data = processor.extractData(response);
        return processor.filterData(data, criteria);
    }
}