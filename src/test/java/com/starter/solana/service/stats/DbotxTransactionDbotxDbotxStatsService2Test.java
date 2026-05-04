package com.starter.solana.service.stats;

import com.starter.solana.service.dbot.records.RecordService;
import com.starter.solana.service.dbot.records.dto.DbotxTransaction;
import com.starter.solana.service.stats.dbotx.DbotxStatsCalculator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class DbotxTransactionDbotxDbotxStatsService2Test {

    @Autowired
    DbotxStatsCalculator dbotxStatsCalculator;

    @Autowired
    RecordService recordService;

    @Test
    void calculateStats() {
//        RecordRequestParams solana = RecordRequestParams.builder().chain("solana").build();
//        RecordResponse allRecords = recordService.getAllRecords(solana);
//        List<Transaction> res = allRecords.getRes();
//        List<Transaction> successTransactions = filterTransactions(res, "G64tUhrkYfPdjUdMfbddDSYGqWsBkdCfZcjpHFTWCrDm", "HUNeYUGpRGPeW2WJPbKCn5eABrGquJXccDdxWwzMh4Vb", "done");
//        List<Transaction> failTransactions = filterTransactions(res, "G64tUhrkYfPdjUdMfbddDSYGqWsBkdCfZcjpHFTWCrDm", "HUNeYUGpRGPeW2WJPbKCn5eABrGquJXccDdxWwzMh4Vb", "fail");
//        Stats stats = transactionStatsService.calculateStats("G64tUhrkYfPdjUdMfbddDSYGqWsBkdCfZcjpHFTWCrDm", "HUNeYUGpRGPeW2WJPbKCn5eABrGquJXccDdxWwzMh4Vb", successTransactions, failTransactions);

    }

    private List<DbotxTransaction> filterTransactions(List<DbotxTransaction> allRecords, String walletAddress, String targetId, String state) {
        return allRecords.stream()
                .filter(transaction -> transaction.getWallet().equals(walletAddress))
                .filter(transaction -> transaction.getFollow().getWallet().equals(targetId))
                .filter(transaction -> transaction.getState().equalsIgnoreCase(state))
                .toList();
    }
}