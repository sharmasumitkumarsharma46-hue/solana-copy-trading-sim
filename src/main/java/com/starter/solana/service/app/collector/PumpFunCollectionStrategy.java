package com.starter.solana.service.app.collector;

import com.starter.solana.service.scraperV2.ScrapingFacade;
import com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.PumpCoinDataFilterCriteria;
import com.starter.solana.service.scraperV2.gmgn.pumpFunCoins.dto.PairData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
@Slf4j
public class PumpFunCollectionStrategy implements TokenCollectionStrategy {
    private final ScrapingFacade<PairData, PumpCoinDataFilterCriteria> pumpCoinsFacade;
    private static final String PUMP_FUN_COMPLETED_URL = "https://gmgn.ai/defi/quotation/v1/pairs/sol/new_pairs/24h?limit=100&orderby=open_timestamp&direction=desc&launchpad=pump&period=24h&filters[]=not_honeypot&filters[]=pump";

    public PumpFunCollectionStrategy(ScrapingFacade<PairData, PumpCoinDataFilterCriteria> pumpCoinsFacade) {
        this.pumpCoinsFacade = pumpCoinsFacade;
    }

    @Override
    public DataSource getSource() {
        return DataSource.GMGN_PUMP_FUN_COMPLETED;
    }

    @Override
    public List<String> collect() {
        log.info("Collecting tokens from PumpFun...");
        try {
            List<String> tokens = pumpCoinsFacade.scrapeData(PUMP_FUN_COMPLETED_URL,
                    PumpCoinDataFilterCriteria.builder().build())
                    .stream()
                    .map(PairData::getAddress)
                    .toList();
            
            log.info("Collected {} tokens from PumpFun", tokens.size());
            return tokens;
        } catch (Exception e) {
            log.error("Error collecting tokens from PumpFun", e);
            return Collections.emptyList();
        }
    }
}