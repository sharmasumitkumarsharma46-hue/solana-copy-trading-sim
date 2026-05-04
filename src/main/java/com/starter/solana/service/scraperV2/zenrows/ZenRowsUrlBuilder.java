package com.starter.solana.service.scraperV2.zenrows;

import org.springframework.web.util.UriComponentsBuilder;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class ZenRowsUrlBuilder {

    private static final String BASE_URL = "https://api.zenrows.com/v1/";
    private static final String API_KEY = "ec26d39fca00c36e348413bcc91b19df1ec8b0b6";

    private final UriComponentsBuilder builder;

    public ZenRowsUrlBuilder() {
        builder = UriComponentsBuilder.fromHttpUrl(BASE_URL)
            .queryParam("apikey", API_KEY);
    }

    public ZenRowsUrlBuilder withTarget(String url) {
        String encodedUrl = URLEncoder.encode(url, StandardCharsets.UTF_8);
        builder.queryParam("url", encodedUrl);
        return this;
    }

    public ZenRowsUrlBuilder withJsRender(boolean jsRender) {
        if (jsRender)
            builder.queryParam("js_render", true);
        return this;
    }

    public ZenRowsUrlBuilder withPremiumProxies(boolean premiumProxies) {
        if (premiumProxies)
            builder.queryParam("premium_proxy", true);
        return this;
    }

    public ZenRowsUrlBuilder withJsInstructions(String instructions) {
        if (instructions == null || instructions.isEmpty())
            return this;

        String cleanInstructions = instructions.trim();

        String firstEncode = URLEncoder.encode(cleanInstructions, StandardCharsets.UTF_8);
        String doubleEncoded = URLEncoder.encode(firstEncode, StandardCharsets.UTF_8);

        builder.queryParam("js_instructions", doubleEncoded);
        return this;
    }

    public String build() {
        return builder.build().toUriString();
    }
}