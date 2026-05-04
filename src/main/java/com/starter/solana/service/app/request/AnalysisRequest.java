package com.starter.solana.service.app.request;

import com.starter.solana.service.scraperV2.strategy.FilterCriteria;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.util.List;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "requestType")
@JsonSubTypes({
        @JsonSubTypes.Type(value = TopTradersScraperAnalysisRequest.class, name = "TOP_TRADERS_SCRAPER"),
        @JsonSubTypes.Type(value = TopTradersTelegramAnalysisRequest.class, name = "TOP_TRADERS_TELEGRAM"),
        @JsonSubTypes.Type(value = TopTradersDuneAnalyticsRequest.class, name = "TOP_TRADERS_DUNE_ANALYTICS"),
        @JsonSubTypes.Type(value = TopTradersPortfolioAnalysisRequest.class, name = "TOP_TRADERS_PORTFOLIO"),
        @JsonSubTypes.Type(value = DefiActivityScraperAnalysisRequest.class, name = "DEFI_ACTIVITY_SCRAPER"),
        @JsonSubTypes.Type(value = DefiActivityPortfolioAnalysisRequest.class, name = "DEFI_ACTIVITY_PORTFOLIO"),
        @JsonSubTypes.Type(value = ExternalWalletsTelegramAnalysisRequest.class, name = "EXTERNAL_WALLETS_TELEGRAM"),
        @JsonSubTypes.Type(value = ExternalWalletsScraperAnalysisRequest.class, name = "EXTERNAL_WALLETS_SCRAPER"),
        @JsonSubTypes.Type(value = ExternalWalletsPortfolioAnalysisRequest.class, name = "EXTERNAL_WALLETS_PORTFOLIO")
})
public interface AnalysisRequest {
    List<FilterCriteria> getFilters();
    AnalysisType getType();
}