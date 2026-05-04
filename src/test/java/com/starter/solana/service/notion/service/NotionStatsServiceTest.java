package com.starter.solana.service.notion.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class NotionStatsServiceTest {

    @Autowired
    NotionStatsService notionStatsService;

    @Test
    void findTaskId() {
        String copyingWallet = "5M3XXSZa7WDoDRr8D6FN1svWQzGXF7872wpzjKdek6zP";
        String copiedWallet = "5pniqbf1MDWT1QWwwg3ASjpRL9oXpV4uhVuoCtri7zVK";

        notionStatsService.findTaskId(copyingWallet, copiedWallet);
    }
}