package com.starter.solana.service.app.strategy;

import com.starter.solana.service.app.collector.DataSource;
import com.starter.solana.service.app.collector.TokenDataCollector;
import com.starter.solana.service.app.processor.WalletAnalysisType;
import com.starter.solana.service.app.processor.WalletProcessor;
import com.starter.solana.service.app.request.AnalysisRequest;
import com.starter.solana.service.app.request.AnalysisType;
import com.starter.solana.service.app.request.TopTradersPortfolioAnalysisRequest;
import com.starter.solana.service.scraperV2.ScrapingFacade;
import com.starter.solana.service.scraperV2.gmgn.topTraders.TopTraderDataFilterCriteria;
import com.starter.solana.service.scraperV2.gmgn.topTraders.dto.TopTraderData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Stream;

@Component
@Slf4j
public class TopTradersPortfolioAnalysisStrategy implements AnalysisStrategy {
    private final TokenDataCollector tokenDataCollector;
    private final WalletProcessor walletProcessor;
    private final ScrapingFacade<TopTraderData, TopTraderDataFilterCriteria> topTradersFacade;

    public TopTradersPortfolioAnalysisStrategy(TokenDataCollector tokenDataCollector, WalletProcessor walletProcessor, ScrapingFacade<TopTraderData, TopTraderDataFilterCriteria> topTradersFacade) {
        this.tokenDataCollector = tokenDataCollector;
        this.walletProcessor = walletProcessor;
        this.topTradersFacade = topTradersFacade;
    }

    @Override
    public AnalysisType getType() {
        return AnalysisType.TOP_TRADERS_PORTFOLIO;
    }

    @Override
    public void execute(AnalysisRequest request) {
        if (!(request instanceof TopTradersPortfolioAnalysisRequest topTradersPortfolioAnalysisRequest))
            throw new IllegalArgumentException("Invalid request type for " + getType() + " analysis");

        List<String> tokenAddresses1 = tokenDataCollector.collectFromSource(DataSource.GMGN_PUMP_FUN_COMPLETED);
        List<String> tokenAddresses2 = tokenDataCollector.collectFromSource(DataSource.GMGN_TRENDING);
        List<String> tokenAddresses3 = tokenDataCollector.collectFromSource(DataSource.GECKO_TERMINAL_20K_LIQ);

        List<String> tokenAddresses = Stream.of(tokenAddresses1, tokenAddresses2, tokenAddresses3)
                .flatMap(List::stream)
                .distinct()
                .toList();

        tokenAddresses.stream()
                .map(tokenAddress -> processTokenWithTopTraders(tokenAddress, topTradersPortfolioAnalysisRequest.getTopTraderDataFilterCriteria()))
                .forEach(wallets -> walletProcessor.processWallets(WalletAnalysisType.PORTFOLIO, wallets, topTradersPortfolioAnalysisRequest.getPortfolioFilterParamsList()));
    }

    private List<String> processTokenWithTopTraders(String tokenAddress, TopTraderDataFilterCriteria criteria) {
        log.info("Processing token with top traders: {}", tokenAddress);
        String topTradersUrlTemplate = "https://gmgn.ai/defi/quotation/v1/tokens/top_traders/sol/{tokenAddress}?orderby=buy_volume_cur&direction=asc";
        String url = topTradersUrlTemplate.replace("{tokenAddress}", tokenAddress);
        List<TopTraderData> tradersData = topTradersFacade.scrapeData(url, criteria);

        return tradersData.stream()
                .map(TopTraderData::getAddress)
                .toList();
    }
}
