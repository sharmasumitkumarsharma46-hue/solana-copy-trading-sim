package com.starter.solana.service.scraperV2;

import com.starter.solana.service.scraperV2.geckotermial.*;
import com.starter.solana.service.scraperV2.geckotermial.dto.PoolData;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.OhlcvDataFilterCriteria;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.OhlcvProcessor;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.OhlcvZenrowsBasicStrategy;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.OhlcvZenrowsSecureStrategy;
import com.starter.solana.service.scraperV2.gmgn.ohlcv.dto.OhlcvData;
import com.starter.solana.service.scraperV2.gmgn.pnl.WalletPnlDataFilterCriteria;
import com.starter.solana.service.scraperV2.gmgn.pnl.WalletPnlProcessor;
import com.starter.solana.service.scraperV2.gmgn.pnl.WalletPnlZenrowsBasicStrategy;
import com.starter.solana.service.scraperV2.gmgn.pnl.WalletPnlZenrowsSecureStrategy;
import com.starter.solana.service.scraperV2.gmgn.pnl.dto.WalletPnlData;
import com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.*;
import com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.dto.PairData;
import com.starter.solana.service.scraperV2.gmgn.topTraders.*;
import com.starter.solana.service.scraperV2.gmgn.topTraders.dto.TopTraderData;
import com.starter.solana.service.scraperV2.gmgn.trendingCoins.*;
import com.starter.solana.service.scraperV2.gmgn.trendingCoins.dto.CoinRank;
import com.starter.solana.service.solscan.SolscanService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ScraperConfig {
    @Bean
    public ScrapingFacade<CoinRank, CoinRankFilterCriteria> trendingCoinsFacade(TrendingCoinProcessor processor) {
        return new ScrapingFacade<>(
                List.of(
                    new TrendingCoinZenrowsBasicStrategy(processor),
                    new TrendingCoinZenrowsSecureStrategy(processor)
                )
        );
    }

    @Bean
    public ScrapingFacade<TopTraderData, TopTraderDataFilterCriteria> topTradersFacade(TopTraderProcessor processor) {
        return new ScrapingFacade<>(
                List.of(
                        new TopTraderZenrowsBasicStrategy(processor),
                        new TopTraderZenrowsSecureStrategy(processor)
                )
        );
    }

    @Bean
    public ScrapingFacade<PairData, PumpCoinDataFilterCriteria> pumpCoinsFacade(PumpCoinProcessor processor) {
        return new ScrapingFacade<>(
                List.of(
                        new PumpCoinZenrowsBasicStrategy(processor),
                        new PumpCoinZenrowsSecureStrategy(processor)
                )
        );
    }

    @Bean
    public ScrapingFacade<PoolData, PoolDataFilterCriteria> trendingTokensFacade(TrendingTokenProcessor processor) {
        return new ScrapingFacade<>(
                List.of(
                        new TrendingTokenZenrowsBasicStrategy(processor),
                        new TrendingTokenZenrowsSecureStrategy(processor)
                )
        );
    }

    @Bean
    public ScrapingFacade<OhlcvData, OhlcvDataFilterCriteria> ohlcvFacade(OhlcvProcessor processor) {
        return new ScrapingFacade<>(
                List.of(
                        new OhlcvZenrowsBasicStrategy(processor),
                        new OhlcvZenrowsSecureStrategy(processor)
                )
        );
    }

    @Bean
    public ScrapingFacade<WalletPnlData, WalletPnlDataFilterCriteria> walletFacade(WalletPnlProcessor processor) {
        return new ScrapingFacade<>(
                List.of(
                        new WalletPnlZenrowsBasicStrategy(processor),
                        new WalletPnlZenrowsSecureStrategy(processor)
                )
        );
    }


}