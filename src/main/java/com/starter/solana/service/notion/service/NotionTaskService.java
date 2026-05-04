package com.starter.solana.service.notion.service;

import com.starter.solana.service.dbot.task.dto.Task;
import com.starter.solana.service.notion.NotionConfig;
import com.starter.solana.service.notion.NotionOperations;
import com.starter.solana.service.notion.NotionPropertyFactory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import notion.api.v1.model.databases.QueryResults;
import notion.api.v1.model.pages.Page;
import notion.api.v1.model.pages.PageParent;
import notion.api.v1.model.pages.PageParentType;
import notion.api.v1.model.pages.PageProperty;
import notion.api.v1.request.pages.CreatePageRequest;
import notion.api.v1.request.pages.UpdatePageRequest;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@Slf4j
public class NotionTaskService {
    private final NotionOperations notionOps;
    private final NotionPropertyFactory propertyFactory;
    private final NotionConfig config;
    private List<Page> dbotxWalletsDatabase = null;
    private List<Page> copyWalletsDatabase = null;
    private List<Page> tasksDatabase = null;


    public NotionTaskService(NotionOperations notionOps, NotionPropertyFactory propertyFactory, NotionConfig config) {
        this.notionOps = notionOps;
        this.propertyFactory = propertyFactory;
        this.config = config;
    }

    public void updateAllTasks(List<Task> tasks) {
        copyWalletsDatabase = notionOps.queryAllPagesDatabase(config.getDbotxCopiedWalletsDatabase());
        dbotxWalletsDatabase = notionOps.queryAllPagesDatabase(config.getCopyingWalletsDatabase());
        tasksDatabase = notionOps.queryAllPagesDatabase(config.getDbotxTasksDatabase());

        List<NotionTaskDetails> notionTaskDetails = tasksDatabase.stream()
                .map(page -> {
                    Map<String, PageProperty> properties = page.getProperties();

                    String taskName = Optional.ofNullable(properties.get("Task name"))
                            .map(PageProperty::getTitle)
                            .filter(list -> !list.isEmpty())
                            .map(List::getFirst)
                            .map(PageProperty.RichText::getPlainText)
                            .orElse("");

                    String dbotxTaskId = Optional.ofNullable(properties.get("Dbotx id"))
                            .map(PageProperty::getRichText)
                            .filter(list -> !list.isEmpty())
                            .map(List::getFirst)
                            .map(PageProperty.RichText::getPlainText)
                            .orElse("");

                    String dbotxWalletId = Optional.ofNullable(properties.get("Copying wallet"))
                            .map(PageProperty::getRelation)
                            .filter(list -> !list.isEmpty())
                            .map(List::getFirst)
                            .map(PageProperty.PageReference::getId)
                            .orElse("");

                    String copyWalletId = Optional.ofNullable(properties.get("Copied wallet"))
                            .map(PageProperty::getRelation)
                            .filter(list -> !list.isEmpty())
                            .map(List::getFirst)
                            .map(PageProperty.PageReference::getId)
                            .orElse("");

                    double buyFee = Optional.ofNullable(properties.get("Buy fee"))
                            .map(PageProperty::getNumber)
                            .map(Number::doubleValue)
                            .orElse(0.0);

                    double sellFee = Optional.ofNullable(properties.get("Sell fee"))
                            .map(PageProperty::getNumber)
                            .map(Number::doubleValue)
                            .orElse(0.0);

                    boolean isTurnedOn = Optional.ofNullable(properties.get("Is turned on"))
                            .map(PageProperty::getCheckbox)
                            .orElse(true);

                    return NotionTaskDetails.builder()
                            .notionPageId(page.getId())
                            .taskName(taskName)
                            .dbotxId(dbotxTaskId)
                            .notionDbotxWalletId(dbotxWalletId)
                            .notionCopyWalletId(copyWalletId)
                            .buyFee(buyFee)
                            .sellFee(sellFee)
                            .enabled(isTurnedOn)
                            .build();
                })
                .toList();


        List<String> notionIds = notionTaskDetails.stream()
                .map(NotionTaskDetails::getDbotxId)
                .toList();

        List<String> dbotxIds = tasks.stream().map(Task::getId).toList();


        notionTaskDetails.stream()
                .filter(taskDetails -> !dbotxIds.contains(taskDetails.getDbotxId()))
                .forEach(task -> deleteTask(task.getNotionPageId()));

        tasks.stream()
                .filter(task -> notionIds.contains(task.getId()))
                .forEach(task -> updateTask(findPageIdForTask(task.getId()), task));

        tasks.stream()
                .filter(task -> !notionIds.contains(task.getId()))
                .forEach(this::createTask);
    }

    public String findPageIdForTask(String id) {
        return tasksDatabase.stream()
                .filter(page -> page.getProperties().get("Dbotx id").getRichText().getFirst().getPlainText().equals(id))
                .map(Page::getId)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Task id not found"));
    }

    public void updateTask(String pageId, Task task) {
        Map<String, PageProperty> properties = createTaskProperties(task);
        UpdatePageRequest request = new UpdatePageRequest(pageId, properties, false);
        notionOps.updatePage(request);
    }

    public void createTask(Task task) {
        PageParent parent = new PageParent(PageParentType.DatabaseId, config.getDbotxTasksDatabase());
        Map<String, PageProperty> properties = createTaskProperties(task);

        CreatePageRequest request = new CreatePageRequest(parent, properties);
        notionOps.createPage(request);
    }

    public void deleteTask(String pageId) {
        notionOps.deletePage(pageId);
    }

    private Map<String, PageProperty> createTaskProperties(Task task) {
        Map<String, PageProperty> properties = new HashMap<>();
        properties.put("Task name", propertyFactory.createTitleProperty(task.getName()));
        properties.put("Dbotx id", propertyFactory.createRichTextProperty(task.getId()));
        properties.put("Copying wallet", propertyFactory.createRelationProperty(findWalletIdInDbotxWalletsDatabase(task.getWalletAddress())));
        properties.put("Copied wallet", propertyFactory.createRelationProperty(findWalletIdInCopyWalletsDatabase(task.getTargetIds().getFirst())));
        properties.put("Buy fee", propertyFactory.createNumberProperty(task.getBuySettings().getPriorityFee()));
        properties.put("Sell fee", propertyFactory.createNumberProperty(task.getSellSettings().getPriorityFee()));
        properties.put("Is turned on", propertyFactory.createCheckboxProperty(task.isEnabled()));
        return properties;
    }

    private String findWalletIdInDbotxWalletsDatabase(String walletAddress) {
        return dbotxWalletsDatabase.stream()
                .filter(page -> page.getProperties().get("Wallet address").getTitle().getFirst().getPlainText().equals(walletAddress))
                .map(Page::getId)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Wallet not found"));
    }

    private String findWalletIdInCopyWalletsDatabase(String walletAddress) {
        return copyWalletsDatabase.stream()
                .filter(page -> page.getProperties().get("Wallet address").getTitle().getFirst().getPlainText().equals(walletAddress))
                .map(Page::getId)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Wallet not found"));
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class NotionTaskDetails {
        private String notionPageId;
        private String taskName;
        private String dbotxId;
        private String notionDbotxWalletId;
        private String notionCopyWalletId;
        private Double buyFee;
        private Double sellFee;
        private boolean enabled;
    }

}
