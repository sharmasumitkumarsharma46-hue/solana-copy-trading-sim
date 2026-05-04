package com.starter.solana.service.notion.service;

import com.starter.solana.service.notion.NotionConfig;
import com.starter.solana.service.notion.NotionOperations;
import com.starter.solana.service.notion.NotionPropertyFactory;
import com.starter.solana.service.notion.dto.NotionTaskDetails;
import com.starter.solana.service.stats.dbotx.DbotxStats;
import lombok.extern.slf4j.Slf4j;
import notion.api.v1.model.databases.QueryResults;
import notion.api.v1.model.pages.Page;
import notion.api.v1.model.pages.PageParent;
import notion.api.v1.model.pages.PageParentType;
import notion.api.v1.model.pages.PageProperty;
import notion.api.v1.request.pages.CreatePageRequest;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class NotionStatsService {

    private final NotionOperations notionOps;
    private final NotionPropertyFactory propertyFactory;
    private final NotionConfig config;

    public NotionStatsService(NotionOperations notionOps, NotionPropertyFactory propertyFactory, NotionConfig config) {
        this.notionOps = notionOps;
        this.propertyFactory = propertyFactory;
        this.config = config;
    }

    private Map<String, PageProperty> createStatsProperties(String name, DbotxStats dbotxStats) {
        Map<String, PageProperty> properties = new HashMap<>();
        properties.put("Date", propertyFactory.createTitleProperty(name));
        properties.put("Task", propertyFactory.createRelationProperty(findTaskId(dbotxStats.getMyWalletAddress(), dbotxStats.getTargetWalletAddress())));
        properties.put("Orders", propertyFactory.createNumberProperty(dbotxStats.getCount().intValue()));
        properties.put("Failed orders", propertyFactory.createNumberProperty(dbotxStats.getFailedCount().intValue()));
        properties.put("P diff avg", propertyFactory.createNumberProperty(dbotxStats.getAveragePriceDifferent().doubleValue() / 100));
        properties.put("Weight p diff avg", propertyFactory.createNumberProperty(dbotxStats.getWeightedAveragePriceDifferent().doubleValue() / 100));
        properties.put("Buy p diff avg", propertyFactory.createNumberProperty(dbotxStats.getBuyAveragePriceDifferent().doubleValue() / 100));
        properties.put("Sell p diff avg", propertyFactory.createNumberProperty(dbotxStats.getSellAveragePriceDifferent().doubleValue() / 100));
        properties.put("Min p diff avg", propertyFactory.createNumberProperty(dbotxStats.getMinPriceDifferent().doubleValue() / 100));
        properties.put("Max p diff avg", propertyFactory.createNumberProperty(dbotxStats.getMaxPriceDifferent().doubleValue() / 100));
        properties.put("ROI", propertyFactory.createNumberProperty(dbotxStats.getRoi().doubleValue() / 100));
        properties.put("PnL", propertyFactory.createNumberProperty(dbotxStats.getPnl().doubleValue()));
        properties.put("Gas costs", propertyFactory.createNumberProperty(dbotxStats.getGasFeesCost().doubleValue()));
        properties.put("Platform fee costs", propertyFactory.createNumberProperty(dbotxStats.getPlatformFeesCost().doubleValue()));
        properties.put("ROI with costs", propertyFactory.createNumberProperty(dbotxStats.getRoiWithoutFees().doubleValue() / 100));
        properties.put("PnL with costs", propertyFactory.createNumberProperty(dbotxStats.getPnlWithoutFees().doubleValue()));
        return properties;
    }

    public void addStatsToDatabase(String name, DbotxStats dbotxStats) {
        PageParent parent = new PageParent(PageParentType.DatabaseId, config.getDbotxStatsDatabase());
        Map<String, PageProperty> newProperties = createStatsProperties(name, dbotxStats);
        CreatePageRequest createPageRequest = new CreatePageRequest(parent, newProperties);
        notionOps.createPage(createPageRequest);
    }

    public String findTaskId(String copyingWalletAddress, String copiedWalletAddress) {
        String dbotxWalletId = findWalletIdInDatabase(config.getCopyingWalletsDatabase(), copyingWalletAddress);
        String copyWalletId = findWalletIdInDatabase(config.getDbotxCopiedWalletsDatabase(), copiedWalletAddress);

        List<Page> pages = notionOps.queryAllPagesDatabase(config.getDbotxTasksDatabase());
        List<NotionTaskDetails> notionTaskDetails = pages.stream()
                .map(page -> {
                    String taskId = page.getId();
                    String taskDbotxWalletId = page.getProperties().get("Copying wallet").getRelation().getFirst().getId();

                    List<String> copyWalletIds = page.getProperties().get("Copied wallet").getRelation()
                            .stream()
                            .map(PageProperty.PageReference::getId)
                            .toList();

                    return new NotionTaskDetails(taskId, taskDbotxWalletId, copyWalletIds);
                })
                .toList();

        NotionTaskDetails foundNotionTaskDetails = notionTaskDetails.stream()
                .filter(taskDetails -> taskDetails.getDbotxWalletId().equalsIgnoreCase(dbotxWalletId))
                .filter(taskDetails -> taskDetails.getCopyWalletIds().stream()
                        .anyMatch(id -> id.equalsIgnoreCase(copyWalletId)))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Task not found"));

        return foundNotionTaskDetails.getId();
    }

    private String findWalletIdInDatabase(String databaseId, String walletAddress) {
        List<Page> pages = notionOps.queryAllPagesDatabase(databaseId);
        return pages.stream()
                .filter(page -> page.getProperties().get("Wallet address").getTitle().getFirst().getPlainText().equals(walletAddress))
                .map(Page::getId)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Wallet not found"));
    }

}
