package com.starter.solana.service.scraper.geckoterminal;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class GeckoTerminalUrlBuilder {
    private String baseUrl = "https://www.geckoterminal.com/solana/pools";
    private final Map<String, String> parameters = new LinkedHashMap<>();

    public enum SortType {
        POOL_CREATION_DATE("-pool_creation_date"),
        TREND_SCORE_1H("-1h_trend_score"),
        TREND_SCORE_6H("-6h_trend_score"),
        TREND_SCORE_24H("-24h_trend_score"),
        VOLUME_24H("-24h_volume"),
        TRANSACTIONS_24H("-24h_transactions"),
        PRICE_CHANGE_24H("-24h_price_percent_change");

        private final String value;

        SortType(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }


    public enum Dex {
        RAYDIUM("raydium"),
        ORCA("orca"),
        METEORA("meteora"),
        RAYDIUM_CLMM("raydium-clmm"),
        FLUXBEAM("fluxbeam"),
        DEXLAB("dexlab");

        private final String value;

        Dex(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

    private GeckoTerminalUrlBuilder() {
    }

    public static GeckoTerminalUrlBuilder builder() {
        return new GeckoTerminalUrlBuilder();
    }

    public GeckoTerminalUrlBuilder withSort(SortType sortType) {
        parameters.put("sort", sortType.getValue());
        return this;
    }

    public GeckoTerminalUrlBuilder withPoolCreationHours(int minHours, int maxHours) {
        parameters.put("pool_creation_hours_ago[gte]", String.valueOf(minHours));
        parameters.put("pool_creation_hours_ago[lte]", String.valueOf(maxHours));
        return this;
    }

    public GeckoTerminalUrlBuilder withLiquidity(int min, int max) {
        parameters.put("liquidity[gte]", String.valueOf(min));
        parameters.put("liquidity[lte]", String.valueOf(max));
        return this;
    }

    public GeckoTerminalUrlBuilder withTransactionCount24h(int min, int max) {
        parameters.put("tx_count_24h[gte]", String.valueOf(min));
        parameters.put("tx_count_24h[lte]", String.valueOf(max));
        return this;
    }

    public GeckoTerminalUrlBuilder withFdvInUsd(int min, int max) {
        parameters.put("fdv_in_usd[gte]", String.valueOf(min));
        parameters.put("fdv_in_usd[lte]", String.valueOf(max));
        return this;
    }

    public GeckoTerminalUrlBuilder withVolume24h(int min, int max) {
        parameters.put("volume_24h[gte]", String.valueOf(min));
        parameters.put("volume_24h[lte]", String.valueOf(max));
        return this;
    }

    public GeckoTerminalUrlBuilder withBuys24h(int min, int max) {
        parameters.put("buys_24h[gte]", String.valueOf(min));
        parameters.put("buys_24h[lte]", String.valueOf(max));
        return this;
    }

    public GeckoTerminalUrlBuilder withSells24h(int min, int max) {
        parameters.put("sells_24h[gte]", String.valueOf(min));
        parameters.put("sells_24h[lte]", String.valueOf(max));
        return this;
    }

    public GeckoTerminalUrlBuilder withTaxes(int minBuyTax, int maxBuyTax, int minSellTax, int maxSellTax) {
        parameters.put("buy_tax[gte]", String.valueOf(minBuyTax));
        parameters.put("buy_tax[lte]", String.valueOf(maxBuyTax));
        parameters.put("sell_tax[gte]", String.valueOf(minSellTax));
        parameters.put("sell_tax[lte]", String.valueOf(maxSellTax));
        return this;
    }

    public GeckoTerminalUrlBuilder withNoHoneypot() {
        parameters.put("no_honeypot", "1");
        return this;
    }

    public GeckoTerminalUrlBuilder withGoodGtScore() {
        parameters.put("good_gt_score", "1");
        return this;
    }

    public GeckoTerminalUrlBuilder withCoingecko() {
        parameters.put("on_coingecko", "1");
        return this;
    }

    public GeckoTerminalUrlBuilder withSocial() {
        parameters.put("has_social", "1");
        return this;
    }

    public GeckoTerminalUrlBuilder withPage(int page) {
        parameters.put("page", String.valueOf(page));
        return this;
    }

    public GeckoTerminalUrlBuilder withDexes(Dex... dexes) {
        String dexList = Arrays.stream(dexes)
                .map(Dex::getValue)
                .collect(Collectors.joining(","));
        parameters.put("dexes", dexList);
        return this;
    }

    public String build() {
        StringBuilder urlBuilder = new StringBuilder(baseUrl);
        urlBuilder.append("?");
        
        parameters.forEach((key, value) -> {
            urlBuilder.append(key).append("=").append(value).append("&");
        });
        
        // Remove last "&"
        return urlBuilder.substring(0, urlBuilder.length() - 1);
    }
}