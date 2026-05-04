package com.starter.solana.service.util;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class MongoIdTimestampExtractorTest {

    @Test
    void extractTimestamp() {
        String mongoId = "671f6e04fa2e7d7a9060a3f5";
        LocalDateTime localDateTime = MongoIdTimestampExtractor.extractTimestamp(mongoId);
        System.out.println(localDateTime);
    }
}