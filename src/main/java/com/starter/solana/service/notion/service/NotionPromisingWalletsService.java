package com.starter.solana.service.notion.service;

import com.starter.solana.service.analyzer.sol.TradingAnalysis;
import com.starter.solana.service.notion.NotionConfig;
import com.starter.solana.service.notion.NotionOperations;
import com.starter.solana.service.notion.NotionPropertyFactory;
import com.starter.solana.service.notion.dto.PromisingWallets;
import notion.api.v1.model.pages.PageParent;
import notion.api.v1.model.pages.PageParentType;
import notion.api.v1.model.pages.PageProperty;
import notion.api.v1.request.pages.CreatePageRequest;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class NotionPromisingWalletsService {

    private final NotionOperations notionOps;
    private final NotionPropertyFactory propertyFactory;
    private final NotionConfig config;

    public NotionPromisingWalletsService(NotionOperations notionOps, NotionPropertyFactory propertyFactory, NotionConfig config) {

        this.notionOps = notionOps;
        this.propertyFactory = propertyFactory;
        this.config = config;
    }

    public void addPromisingWalletsToDatabase(PromisingWallets tradingAnalysis) {
        PageParent parent = new PageParent(PageParentType.DatabaseId, config.getPromisingWalletsDatabase());

        Map<String, PageProperty> promisingWalletProperties = createPromisingWalletProperties(tradingAnalysis);

        CreatePageRequest createPageRequest = new CreatePageRequest(parent, promisingWalletProperties);
        notionOps.createPage(createPageRequest);
    }

    private Map<String, PageProperty> createPromisingWalletProperties(PromisingWallets tradingAnalysis) {
        Map<String, PageProperty> properties = new HashMap<>();
        properties.put("Copy wallet", propertyFactory.createTitleProperty(tradingAnalysis.getWalletAddress()));
        properties.put("All metrics", propertyFactory.createRichTextProperty(tradingAnalysis.getFullReport()));
        properties.put("GMGN", propertyFactory.createUrlProperty("https://gmgn.ai/sol/address/" + tradingAnalysis.getWalletAddress()));
        properties.put("Description", propertyFactory.createRichTextProperty(""));
        return properties;
    }
}
