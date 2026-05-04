package com.starter.solana.service.app.collector;

import com.starter.solana.service.scraperV2.ScrapingFacade;
import com.starter.solana.service.scraperV2.geckotermial.PoolDataFilterCriteria;
import com.starter.solana.service.scraperV2.geckotermial.dto.PoolData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
public class GeckoTerminal20KCollectionStrategy implements TokenCollectionStrategy{
    private final ScrapingFacade<PoolData, PoolDataFilterCriteria> trendingTokensFacade;
    private static final String GECKO_TERMINAL_URL = "https://app.geckoterminal.com/api/p1/solana/pools?include=dex%2Cdex.network%2Cdex.network.network_metric%2Ctokens&page=1&include_network_metrics=true&include_meta=1&liquidity%5Bgte%5D=20000&liquidity%5Blte%5D=1000000&pool_creation_hours_ago%5Bgte%5D=1&pool_creation_hours_ago%5Blte%5D=24&sort=-24h_trend_score&networks=solana";

    @Value("${solscan.token.sol}")
    private String sol;

    @Value("${solscan.token.wsol}")
    private String wsol;

    public GeckoTerminal20KCollectionStrategy(ScrapingFacade<PoolData, PoolDataFilterCriteria> trendingTokensFacade) {
        this.trendingTokensFacade = trendingTokensFacade;
    }

    @Override
    public DataSource getSource() {return DataSource.GECKO_TERMINAL_20K_LIQ;}

    @Override
    public List<String> collect() {
        log.info("Collecting tokens from gecko terminal");
        return trendingTokensFacade.scrapeData(GECKO_TERMINAL_URL, PoolDataFilterCriteria.builder().build())
                .stream()
                .map(PoolData::getAddress)
                .filter(address -> !address.equals(sol) && !address.equals(wsol))
                .toList();
    }
}
