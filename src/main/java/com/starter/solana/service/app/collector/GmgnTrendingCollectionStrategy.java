package com.starter.solana.service.app.collector;

import com.starter.solana.service.scraperV2.ScrapingFacade;
import com.starter.solana.service.scraperV2.gmgn.trendingCoins.CoinRankFilterCriteria;
import com.starter.solana.service.scraperV2.gmgn.trendingCoins.dto.CoinRank;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
public class GmgnTrendingCollectionStrategy implements TokenCollectionStrategy {
    private final ScrapingFacade<CoinRank, CoinRankFilterCriteria> trendingCoinsFacade;
    private static final String GMGN_TRENDING_URL = "https://gmgn.ai/defi/quotation/v1/rank/sol/swaps/1h?orderby=swaps&direction=desc&filters[]=renounced&filters[]=frozen&filters[]=burn&filters[]=distribed&min_liquidity=20000&max_created=24h";

    public GmgnTrendingCollectionStrategy(ScrapingFacade<CoinRank, CoinRankFilterCriteria> trendingCoinsFacade) {
        this.trendingCoinsFacade = trendingCoinsFacade;
    }

    @Override
    public DataSource getSource() {
        return DataSource.GMGN_TRENDING;
    }

    @Override
    public List<String> collect() {
        log.info("Collecting tokens from GMGN Trending...");
        return trendingCoinsFacade.scrapeData(GMGN_TRENDING_URL, CoinRankFilterCriteria.builder().build())
                .stream()
                .map(CoinRank::getAddress)
                .toList();
    }
}