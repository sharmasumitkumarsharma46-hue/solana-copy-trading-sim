package com.starter.solana.service.app.request;

import lombok.Getter;

@Getter
public enum AnalysisType {
    TOP_TRADERS_TELEGRAM("TopTraders Telegram Analysis"),
    TOP_TRADERS_SCRAPER("TopTraders Scraper Analysis"),
    TOP_TRADERS_DUNE_ANALYTICS("Dune Analytics Top Traders Analysis"),
    TOP_TRADERS_PORTFOLIO("Top Traders Portfolio Analysis"),
    DEFI_ACTIVITY_SCRAPER("Defi Activity by Scraper Analysis"),
    DEFI_ACTIVITY_PORTFOLIO("Defi Activity by Portfolio Analysis"),
    EXTERNAL_WALLETS_TELEGRAM("External Wallets Telegram Analysis"),
    EXTERNAL_WALLETS_SCRAPER("External Wallets Scraper Analysis"),
    EXTERNAL_WALLETS_PORTFOLIO("External Wallets Portfolio Analysis");

    private final String name;
    
    AnalysisType(String name) {
        this.name = name;
    }

}