package com.starter.solana.service.scraper.proxy;

public class ProxyHandlerFactory {
    public static ProxyHandler getHandler(ProxyStrategy strategy) {
        return switch (strategy) {
            case WITH_PREMIUM_PROXIES -> new PremiumProxyHandler();
            case WITHOUT_PROXIES -> new NoProxyHandler();
        };
    }
}