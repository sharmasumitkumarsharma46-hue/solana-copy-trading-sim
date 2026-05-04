package com.starter.solana.service.dune;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DuneServiceTest {

    @Autowired
    private DuneService duneService;

    @Test
    void getQueryResults() {
        duneService.executeQuery("queryId", null);
    }
}