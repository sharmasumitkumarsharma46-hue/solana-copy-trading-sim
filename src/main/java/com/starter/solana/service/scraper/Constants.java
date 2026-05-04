package com.starter.solana.service.scraper;

import com.starter.solana.service.scraper.geckoterminal.GeckoTerminalUrlBuilder;

public final class Constants {
    public static final String GECKO_TERMINAL_URL = GeckoTerminalUrlBuilder.builder()
            .withLiquidity(20_000, 1_000_000)
            .withPoolCreationHours(1, 24)
            .withTransactionCount24h(1_000, 1_000_000)
            .withSort(GeckoTerminalUrlBuilder.SortType.POOL_CREATION_DATE)
            .withPage(1)
            .build();

    public static final String GECKO_TERMINAL_URL_2 = GeckoTerminalUrlBuilder.builder()
            .withSort(GeckoTerminalUrlBuilder.SortType.TREND_SCORE_6H)
            .build();

    public static final String TRENDING_COINS_URL = "https://gmgn.ai/?chain=sol&tab=trending";
    public static final String BLUE_CHIPS_URL = "https://gmgn.ai/?chain=sol&tab=bluechip";
    public static final String PUMP_COIN_URL = "https://gmgn.ai/meme?chain=sol&tab=complete";
    public static final String TOP_TRADERS_URL_TEMPLATE = "https://gmgn.ai/sol/token/{tokenAddress}?tab=traders";
    public static final int SCROLL_COUNT = 6;
    public static final int MAX_RETRIES = 2;
    public static final int RETRY_DELAY = 20000;

    private Constants() {}
}