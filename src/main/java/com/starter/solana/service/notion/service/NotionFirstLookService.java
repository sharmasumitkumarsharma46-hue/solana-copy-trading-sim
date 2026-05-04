package com.starter.solana.service.notion.service;

import com.starter.solana.service.notion.NotionConfig;
import com.starter.solana.service.notion.NotionOperations;
import com.starter.solana.service.notion.NotionPropertyFactory;
import notion.api.v1.model.common.OptionColor;
import notion.api.v1.model.databases.DatabaseProperty;
import notion.api.v1.model.databases.QueryResults;
import notion.api.v1.model.pages.Page;
import notion.api.v1.model.pages.PageProperty;
import notion.api.v1.request.pages.UpdatePageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class NotionFirstLookService {

    private final NotionOperations notionOps;
    private final NotionPropertyFactory propertyFactory;
    private final NotionConfig config;

    public NotionFirstLookService(NotionOperations notionOps, NotionPropertyFactory propertyFactory, NotionConfig config) {
        this.notionOps = notionOps;
        this.propertyFactory = propertyFactory;
        this.config = config;
    }

    public void updateColumn(Page copyWalletPage, String fieldName, String value) {
        Map<String, PageProperty> properties = copyWalletPage.getProperties();

        PageProperty richTextProperty = propertyFactory.createLongRichTextProperty(value);
        properties.put(fieldName, richTextProperty);

        PageProperty property = new PageProperty();
        DatabaseProperty.Select.Option option = new DatabaseProperty.Select.Option(null, "REFRESH DATA", OptionColor.Orange, null);
        property.setSelect(option);
        properties.put("Action", property);

        UpdatePageRequest updatePageRequest = new UpdatePageRequest(copyWalletPage.getId(), properties);
        notionOps.updatePage(updatePageRequest);
    }

    public void updateColumn(Page copyWalletPage, String fieldName, String newValue, boolean replace) {
        Map<String, PageProperty> properties = copyWalletPage.getProperties();

        String valueToSet;

        if (replace) {
            valueToSet = newValue;
        } else {
            PageProperty existingProperty = properties.get(fieldName);
            String existingValue = "";
            if (existingProperty != null && existingProperty.getRichText() != null) {
                existingValue = existingProperty.getRichText().stream()
                        .map(PageProperty.RichText::getPlainText)
                        .collect(Collectors.joining());
            }

            valueToSet = existingValue.isEmpty() ? newValue : existingValue + "\n" + newValue;
        }

        PageProperty richTextProperty = propertyFactory.createLongRichTextProperty(valueToSet);
        properties.put(fieldName, richTextProperty);

        PageProperty property = new PageProperty();
        DatabaseProperty.Select.Option option = new DatabaseProperty.Select.Option(null, "REFRESH DATA", OptionColor.Orange, null);
        property.setSelect(option);
        properties.put("Action", property);

        UpdatePageRequest updatePageRequest = new UpdatePageRequest(copyWalletPage.getId(), properties);
        notionOps.updatePage(updatePageRequest);
    }

    public List<Page> findDatabase() {
        return notionOps.queryAllPagesDatabase(config.getFirstLookDatabase());
    }

}
