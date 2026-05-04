package com.starter.solana.service.app.strategy;

import com.starter.solana.service.app.collector.DataSource;
import com.starter.solana.service.app.collector.TokenDataCollector;
import com.starter.solana.service.app.processor.WalletAnalysisType;
import com.starter.solana.service.app.processor.WalletProcessor;
import com.starter.solana.service.app.request.AnalysisRequest;
import com.starter.solana.service.app.request.AnalysisType;
import com.starter.solana.service.app.request.TopTradersDuneAnalyticsRequest;
import com.starter.solana.service.dune.DuneTopTradersService;
import com.starter.solana.service.dune.TopTradersQueryParameters;
import com.starter.solana.service.dune.dto.query.TraderData;
import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Component
@Slf4j
public class TopTradersDuneAnalyticsStrategy implements AnalysisStrategy {
    private final TokenDataCollector tokenDataCollector;
    private final WalletProcessor walletProcessor;
    private final DuneTopTradersService duneTopTradersService;

    public TopTradersDuneAnalyticsStrategy(TokenDataCollector tokenDataCollector, WalletProcessor walletProcessor, DuneTopTradersService duneTopTradersService) {
        this.tokenDataCollector = tokenDataCollector;
        this.walletProcessor = walletProcessor;
        this.duneTopTradersService = duneTopTradersService;
    }

    @Override
    public AnalysisType getType() {
        return AnalysisType.TOP_TRADERS_DUNE_ANALYTICS;
    }

    @Override
    public void execute(AnalysisRequest request) {
        if (!(request instanceof TopTradersDuneAnalyticsRequest topTradersRequest))
            throw new IllegalArgumentException("Invalid request type for " + getType() + " analysis");

        List<String> tokenAddresses = new ArrayList<>(tokenDataCollector.collectFromSource(DataSource.GECKO_TERMINAL_24_48H_PUMP_FUN));
        Collections.shuffle(tokenAddresses);

        List<List<String>> batches = Lists.partition(tokenAddresses, 10);

        List<String> wallets = batches.stream()
                .map(batch ->
                        TopTradersQueryParameters.builder()
                            .tokenAddress0(getOrNull(batch, 0))
                            .tokenAddress1(getOrNull(batch, 1))
                            .tokenAddress2(getOrNull(batch, 2))
                            .tokenAddress3(getOrNull(batch, 3))
                            .tokenAddress4(getOrNull(batch, 4))
                            .tokenAddress5(getOrNull(batch, 5))
                            .tokenAddress6(getOrNull(batch, 6))
                            .tokenAddress7(getOrNull(batch, 7))
                            .tokenAddress8(getOrNull(batch, 8))
                            .tokenAddress9(getOrNull(batch, 9))
                            .build())
                .map(params -> duneTopTradersService.executeQueryAndWaitForResult(params).getResult().getRows())
                .flatMap(Collection::stream)
                .map(TraderData::getTraderId)
                .distinct()
                .toList();

        log.info("Processing unique wallets from dune: {}", wallets.size());

        walletProcessor.processWallets(WalletAnalysisType.PORTFOLIO, wallets, topTradersRequest.getPortfolioFilterParamsList());
    }

    public static <T> T getOrNull(List<T> list, int index) {
        return index < list.size() ? list.get(index) : null;
    }

}


