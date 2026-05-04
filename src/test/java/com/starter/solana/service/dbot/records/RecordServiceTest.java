package com.starter.solana.service.dbot.records;

import com.starter.solana.service.dbot.records.dto.RecordResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class RecordServiceTest {

    @Autowired
    RecordService recordService;

    @Test
    void getAllRecords() {
//        String targetWallet = "2q1wMb5JDSPmaqs2bx63VFYeEaH55kSY9QxEBwJcsSYx";
        String targetWallet = "ERGP4HriN3U8vEgZnEDWyyUxyUCoqBHnmdEPUKjerUx1";

        RecordRequestParams solana = RecordRequestParams.builder()
                .chain("solana")
                .targetWallet(targetWallet)
                .build();

        RecordResponse allRecords = recordService.getAllRecords(solana);

        System.out.println("wait");
        System.out.println(allRecords);
    }
}