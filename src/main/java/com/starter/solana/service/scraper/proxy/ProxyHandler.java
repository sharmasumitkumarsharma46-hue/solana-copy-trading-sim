package com.starter.solana.service.scraper.proxy;

import com.starter.solana.service.scraper.ZenRowsUrlBuilder;

public interface ProxyHandler {
    ZenRowsUrlBuilder applyProxy(ZenRowsUrlBuilder builder);
}