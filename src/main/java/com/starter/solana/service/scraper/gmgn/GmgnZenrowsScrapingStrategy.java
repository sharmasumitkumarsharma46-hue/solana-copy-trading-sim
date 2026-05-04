package com.starter.solana.service.scraper.gmgn;

import com.starter.solana.service.scraper.FilterCriteria;
import com.starter.solana.service.scraper.ScrapedData;
import com.starter.solana.service.scraper.ScrapingStrategy;
import com.starter.solana.service.scraper.ZenRowsUrlBuilder;
import com.starter.solana.service.scraper.proxy.ProxyHandler;
import com.starter.solana.service.scraper.proxy.ProxyHandlerFactory;
import com.starter.solana.service.scraper.proxy.ProxyStrategy;
import lombok.extern.slf4j.Slf4j;
import org.apache.hc.client5.http.fluent.Request;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public abstract class GmgnZenrowsScrapingStrategy<T extends ScrapedData, C extends FilterCriteria> implements ScrapingStrategy<T, C> {

    private final ProxyStrategy proxyStrategy;

    protected GmgnZenrowsScrapingStrategy(ProxyStrategy proxyStrategy) {
        this.proxyStrategy = proxyStrategy;
    }

    @Override
    public List<T> scrape(String url, C criteria) throws Exception {
        List<String> htmlPageSources = collectPageSources(url);
        List<T> records = processPageSources(htmlPageSources);
        return filterData(records, criteria);
    }

    public List<String> collectPageSources(String url) throws IOException {
        int pixelsToScroll = 700;
        List<String> pageSources = new ArrayList<>();
        ProxyHandler proxyHandler = ProxyHandlerFactory.getHandler(proxyStrategy);

        log.info("Starting collection of page sources {}", proxyStrategy.name());

        for (int i = 1; i <= 8; i++) {
            ZenRowsUrlBuilder builder = new ZenRowsUrlBuilder()
                    .withTarget(url)
                    .withJsRender(true)
                    .withJsInstructions(instructions(pixelsToScroll * i));

            builder = proxyHandler.applyProxy(builder);
            String zenrowsEncodedUrl = builder.build();

            String pageSource = Request.get(zenrowsEncodedUrl)
                    .execute().returnContent().asString();

            pageSources.add(pageSource);
            log.info("Page source collected for page {} / 8", i);
        }

        return pageSources;
    }

    private String instructions(int scrollPosition) {
        String instructions = String.format("""
        [
            {"wait_for": ".button[aria-label='Close']"},
            {"click": ".button[aria-label='Close']"},
            {"wait": 1000},
            {"evaluate": "document.querySelector('.g-table-tbody-virtual-holder').scrollTo(0, %d)"}
        ]
        """, scrollPosition);

        return instructions.trim();
    }

    protected abstract List<T> processPageSources(List<String> pageSources);

    protected abstract List<T> filterData(List<T> data, C criteria);

}
