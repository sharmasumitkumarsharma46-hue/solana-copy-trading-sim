package com.starter.solana.service.util;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

public class MongoIdTimestampExtractor {
    public static LocalDateTime extractTimestamp(String mongoId) {
        // Wyodrbnij pierwsze 8 znakw z identyfikatora MongoDB
        String timestampHex = mongoId.substring(0, 8);

        // Przekonwertuj warto szesnastkow na liczb cakowit
        int timestamp = Integer.parseInt(timestampHex, 16);

        // Utwrz obiekt Instant na podstawie znacznika czasu
        Instant instant = Instant.ofEpochSecond(timestamp);

        // Przekonwertuj Instant na LocalDateTime
        LocalDateTime creationDateTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());

        return creationDateTime;
    }

}