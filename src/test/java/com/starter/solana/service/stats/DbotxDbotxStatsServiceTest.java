package com.starter.solana.service.stats;

import com.starter.solana.service.stats.dbotx.DbotxStats;
import com.starter.solana.service.stats.dbotx.DbotxStatsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class DbotxDbotxStatsServiceTest {

    @Autowired
    DbotxStatsService dbotxStatsService;

    @Test
    void takeStats() {
        long from = 1731679535;
        long from2 = 1731765935;
        long to = 1732111535;
        List<DbotxStats> stats = dbotxStatsService.takeStats(from2, to);
        System.out.println("stats");
    }
}