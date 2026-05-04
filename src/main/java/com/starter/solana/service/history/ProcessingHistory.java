package com.starter.solana.service.history;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "processing_history")
@Data
public class ProcessingHistory {
    @Id
    private String id;
    @Indexed(unique = true)
    private String walletAddress;
    private LocalDateTime lastProcessed;
}