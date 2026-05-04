package com.starter.solana.service.notion;

import com.starter.solana.service.notion.NotionOperations;
import lombok.extern.slf4j.Slf4j;
import notion.api.v1.NotionClient;
import notion.api.v1.model.databases.QueryResults;
import notion.api.v1.model.pages.Page;
import notion.api.v1.model.pages.PageProperty;
import notion.api.v1.request.databases.QueryDatabaseRequest;
import notion.api.v1.request.pages.CreatePageRequest;
import notion.api.v1.request.pages.UpdatePageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.retry.backoff.FixedBackOffPolicy;
import org.springframework.retry.policy.SimpleRetryPolicy;
import org.springframework.retry.support.RetryTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class NotionTemplate implements NotionOperations {
    private final NotionClient client;
    private final RetryTemplate retryTemplate;

    private static final int NOTION_TEXT_LIMIT = 2000;


    @Autowired
    public NotionTemplate(NotionClient client) {
        this.client = client;
        this.retryTemplate = createRetryTemplate();
    }

    @Override
    public QueryResults queryDatabase(String databaseId) {
        return retryTemplate.execute(context -> {
            try {
                QueryDatabaseRequest query = new QueryDatabaseRequest(databaseId);
                return client.queryDatabase(query);
            } catch (Exception e) {
                log.error("Error querying database: {}", e.getMessage());
                throw e;
            }
        });
    }

    @Override
    public List<Page> queryAllPagesDatabase(String databaseId) {
        return retryTemplate.execute(context -> {
            try {
                List<Page> allPages = new ArrayList<>();
                String nextCursor = null;
                Boolean hasMore;

                do {
                    QueryDatabaseRequest query = new QueryDatabaseRequest(databaseId, null, null, nextCursor, 100);

                    QueryResults currentResults = client.queryDatabase(query);
                    allPages.addAll(currentResults.getResults());

                    hasMore = currentResults.getHasMore();
                    nextCursor = currentResults.getNextCursor();

                    log.info("Fetched {} pages from database: {}. Total pages so far: {}",
                            currentResults.getResults().size(), databaseId, allPages.size());

                }
                while (Boolean.TRUE.equals(hasMore) && nextCursor != null);

                log.info("Finished fetching all pages from database: {}. Total pages: {}",
                        databaseId, allPages.size());

                return allPages;

            } catch (Exception e) {
                log.error("Error querying database: {}", e.getMessage());
                throw e;
            }
        });
    }

    @Override
    public void createPage(CreatePageRequest request) {
        retryTemplate.execute(context -> {
            client.createPage(request);
            return null;
        });
    }

    @Override
    public void updatePage(UpdatePageRequest request) {
        retryTemplate.execute(context -> {
            // Sprawdzamy czy ktre z properties zawiera za dugi tekst
            Map<String, PageProperty> properties = request.getProperties();
            for (Map.Entry<String, PageProperty> entry : properties.entrySet()) {
                PageProperty property = entry.getValue();
                if (property.getRichText() != null && !property.getRichText().isEmpty()) {
                    List<PageProperty.RichText> richTextObjects = property.getRichText();
                    for (PageProperty.RichText richTextObject : richTextObjects) {
                        if (richTextObject.getText() != null &&
                                richTextObject.getText().getContent().length() > NOTION_TEXT_LIMIT) {
                            // Dzielimy tekst na czci
                            String content = richTextObject.getText().getContent();
                            List<String> chunks = splitTextIntoChunks(content, NOTION_TEXT_LIMIT);

                            // Tworzymy nowe rich text objects dla kadej czci
                            List<PageProperty.RichText> newRichTextObjects = new ArrayList<>();
                            for (String chunk : chunks) {
                                PageProperty.RichText newObject = new PageProperty.RichText();
                                PageProperty.RichText.Text text = new PageProperty.RichText.Text();
                                text.setContent(chunk);
                                newObject.setText(text);
                                newRichTextObjects.add(newObject);
                            }

                            // Zastpujemy oryginalny obiekt podzielonymi czciami
                            property.setRichText(newRichTextObjects);
                        }
                    }
                }
            }

            client.updatePage(request);
            return null;
        });
    }

    private List<String> splitTextIntoChunks(String text, int chunkSize) {
        List<String> chunks = new ArrayList<>();
        int length = text.length();

        for (int i = 0; i < length; i += chunkSize) {
            int end = Math.min(length, i + chunkSize);
            if (end < length) {
                int lastNewLine = text.lastIndexOf('\n', end);
                int lastSpace = text.lastIndexOf(' ', end);
                int splitPoint = Math.max(lastNewLine, lastSpace);
                if (splitPoint > i) {
                    end = splitPoint + 1;
                }
            }
            chunks.add(text.substring(i, end));
        }

        return chunks;
    }

    @Override
    public void deletePage(String pageId) {
        retryTemplate.execute(context -> {
            UpdatePageRequest updatePageRequest = new UpdatePageRequest(pageId, Map.of(), true);
            client.updatePage(updatePageRequest);
            return null;
        });
    }

    private RetryTemplate createRetryTemplate() {
        RetryTemplate template = new RetryTemplate();

        SimpleRetryPolicy retryPolicy = new SimpleRetryPolicy();
        retryPolicy.setMaxAttempts(10);

        FixedBackOffPolicy backOffPolicy = new FixedBackOffPolicy();
        backOffPolicy.setBackOffPeriod(10000);

        template.setRetryPolicy(retryPolicy);
        template.setBackOffPolicy(backOffPolicy);

        return template;
    }
}