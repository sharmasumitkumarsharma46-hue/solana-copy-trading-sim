package com.starter.solana.service.scraperV2.geckotermial;

import com.starter.solana.service.scraperV2.geckotermial.dto.GeckoTerminalResponse;
import com.starter.solana.service.scraperV2.geckotermial.dto.PoolData;
import com.starter.solana.service.scraperV2.strategy.ScrapingStrategy;
import com.starter.solana.service.scraperV2.zenrows.ZenRowsService;
import com.starter.solana.service.scraperV2.zenrows.ZenRowsUrlBuilder;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public class TrendingTokenZenrowsSecureStrategy implements ScrapingStrategy<PoolData, PoolDataFilterCriteria> {
    private final TrendingTokenProcessor processor;

    public TrendingTokenZenrowsSecureStrategy(TrendingTokenProcessor processor) {
        this.processor = processor;
    }

    @Override
    public List<PoolData> scrape(String url, PoolDataFilterCriteria criteria) {
        ZenRowsUrlBuilder builder = new ZenRowsUrlBuilder()
                .withTarget(url)
                .withJsRender(false)
                .withPremiumProxies(true);

        String sourceCode = ZenRowsService.takeSourceCode(builder);

        GeckoTerminalResponse response = processor.parseResponse(sourceCode);

        return response.getIncluded().parallelStream()
                .filter(included -> included.getType().equals("token"))
                .map(included -> included.getAttributes().getAddress())
                .map(address -> PoolData.builder()
                        .tokenAddress(address)
                        .build())
                .toList();
    }
}