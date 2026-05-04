package com.starter.solana.service.scraper.proxy;

import com.starter.solana.service.scraper.ZenRowsUrlBuilder;

public class NoProxyHandler implements ProxyHandler {
    @Override
    public ZenRowsUrlBuilder applyProxy(ZenRowsUrlBuilder builder) {
        return builder.withPremiumProxies(false);
    }
}