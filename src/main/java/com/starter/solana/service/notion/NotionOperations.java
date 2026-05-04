package com.starter.solana.service.notion;

import notion.api.v1.model.databases.QueryResults;
import notion.api.v1.model.pages.Page;
import notion.api.v1.request.pages.CreatePageRequest;
import notion.api.v1.request.pages.UpdatePageRequest;

import java.util.List;

public interface NotionOperations {
    List<Page> queryAllPagesDatabase(String databaseId);
    QueryResults queryDatabase(String databaseId);
    void createPage(CreatePageRequest request);
    void updatePage(UpdatePageRequest request);
    void deletePage(String pageId);
}