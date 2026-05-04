package com.starter.solana.service.scraperV2.gmgn.trendingCoins;


import com.starter.solana.service.scraperV2.gmgn.trendingCoins.dto.CoinRank;
import com.starter.solana.service.scraperV2.gmgn.trendingCoins.dto.TrendingCoinResponse;
import com.starter.solana.service.scraperV2.strategy.ScrapingStrategy;
import com.starter.solana.service.scraperV2.zenrows.ZenRowsService;
import com.starter.solana.service.scraperV2.zenrows.ZenRowsUrlBuilder;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public class TrendingCoinZenrowsSecureStrategy implements ScrapingStrategy<CoinRank, CoinRankFilterCriteria> {
    private final TrendingCoinProcessor processor;

    public TrendingCoinZenrowsSecureStrategy(TrendingCoinProcessor processor) {
        this.processor = processor;
    }

    @Override
    public List<CoinRank> scrape(String url, CoinRankFilterCriteria criteria) {
        ZenRowsUrlBuilder builder = new ZenRowsUrlBuilder()
                .withTarget(url)
                .withJsRender(false)
                .withPremiumProxies(true);

        String sourceCode = ZenRowsService.takeSourceCode(builder);

        TrendingCoinResponse response = processor.parseResponse(sourceCode);
        List<CoinRank> data = processor.extractData(response);
        return processor.filterData(data, criteria);
    }
}