package com.starter.solana.service.scraper;

import com.starter.solana.service.scraper.geckoterminal.GeckoTerminalData;
import com.starter.solana.service.scraper.geckoterminal.GeckoTerminalFilterCriteria;
import com.starter.solana.service.scraper.geckoterminal.GeckoTerminalZenrowsStrategy;
import com.starter.solana.service.scraper.gmgn.pumpCoin.PumpCoinData;
import com.starter.solana.service.scraper.gmgn.pumpCoin.PumpCoinFilterCriteria;
import com.starter.solana.service.scraper.gmgn.topTraders.*;
import com.starter.solana.service.scraper.gmgn.trendingCoins.TrendingCoinsData;
import com.starter.solana.service.scraper.gmgn.trendingCoins.TrendingCoinsFilterCriteria;
import com.starter.solana.service.scraper.proxy.ProxyStrategy;
import com.starter.solana.service.scraper.gmgn.pumpCoin.PumpCoinGmgnSeleniumStrategy;
import com.starter.solana.service.scraper.gmgn.pumpCoin.PumpCoinGmgnZenrowsStrategy;
import com.starter.solana.service.scraper.gmgn.trendingCoins.TrendingCoinSeleniumStrategy;
import com.starter.solana.service.scraper.gmgn.trendingCoins.TrendingCoinZenrowsStrategy;
import com.starter.solana.service.selenium.ClickService;
import com.starter.solana.service.selenium.ScrollService;
import com.starter.solana.service.solscan.SolscanService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration("oldConfig")
public class ScraperConfig {
    @Bean("oldBean1")
    public ScrapingFacade<TrendingCoinsData, TrendingCoinsFilterCriteria> trendingCoinsFacade(ClickService clickService, ScrollService scrollService) {
        return new ScrapingFacade<>(
                List.of(
                        new TrendingCoinZenrowsStrategy(ProxyStrategy.WITHOUT_PROXIES),
                        new TrendingCoinZenrowsStrategy(ProxyStrategy.WITH_PREMIUM_PROXIES),
                        new TrendingCoinSeleniumStrategy(clickService, scrollService)
                )
        );
    }

    @Bean("oldBean2")
    public ScrapingFacade<PumpCoinData, PumpCoinFilterCriteria> pumpCoinFacade(ClickService clickService, ScrollService scrollService) {
        return new ScrapingFacade<>(
                List.of(
                        new PumpCoinGmgnZenrowsStrategy(ProxyStrategy.WITHOUT_PROXIES),
                        new PumpCoinGmgnZenrowsStrategy(ProxyStrategy.WITH_PREMIUM_PROXIES),
                        new PumpCoinGmgnSeleniumStrategy(clickService, scrollService)
                )
        );
    }

    @Bean("oldBean3")
    public ScrapingFacade<TopTradersData, TopTradersFilterCriteria> topTradersFacade() {
        return new ScrapingFacade<>(
                List.of(
                        new TopTradersZenrowsStrategy(ProxyStrategy.WITHOUT_PROXIES),
                        new TopTradersZenrowsStrategy(ProxyStrategy.WITH_PREMIUM_PROXIES)
                )
        );
    }

    @Bean
    public ScrapingFacade<GeckoTerminalData, GeckoTerminalFilterCriteria> geckoTerminalFacade(SolscanService solscanService) {
        return new ScrapingFacade<>(
                List.of(
                        new GeckoTerminalZenrowsStrategy(ProxyStrategy.WITHOUT_PROXIES, solscanService),
                        new GeckoTerminalZenrowsStrategy(ProxyStrategy.WITH_PREMIUM_PROXIES, solscanService)
                )
        );
    }

}
