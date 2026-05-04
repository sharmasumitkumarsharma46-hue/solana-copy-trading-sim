package com.starter.solana.service.notion;

import lombok.Getter;
import notion.api.v1.NotionClient;
import notion.api.v1.http.OkHttp4Client;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Getter
public class NotionConfig {
    @Value("${notion.database.dbotx.stats}")
    private String dbotxStatsDatabase;

    @Value("${notion.database.dbotx.tasks}")
    private String dbotxTasksDatabase;

    @Value("${notion.database.dbotx.copied-wallets}")
    private String dbotxCopiedWalletsDatabase;


    @Value("${notion.database.sharp.stats}")
    private String sharpStatsDatabase;

    @Value("${notion.database.sharp.tasks}")
    private String sharpTasksDatabase;

    @Value("${notion.database.sharp.copied-wallets}")
    private String sharpCopiedWalletsDatabase;


    @Value("${notion.database.promising-wallets}")
    private String promisingWalletsDatabase;

    @Value("${notion.database.first-look}")
    private String firstLookDatabase;

    @Value("${notion.database.copying-wallets}")
    private String copyingWalletsDatabase;

    @Bean
    public NotionClient notionClient(@Value("${notion.api.token}") String token) {
        NotionClient client = new NotionClient(token);
        OkHttp4Client okHttp4Client = new OkHttp4Client(30000, 30000, 30000);
        client.setHttpClient(okHttp4Client);
        return client;
    }
}