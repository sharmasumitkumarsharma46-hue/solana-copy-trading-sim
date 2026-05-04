package com.starter.solana.service.history;

import com.mongodb.client.result.DeleteResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/processing-tracker")
public class ProcessingTrackerController {
    private final ProcessingHistoryRepository processingHistoryRepository;
    private final int daysThreshold;

    public ProcessingTrackerController(ProcessingHistoryRepository processingHistoryRepository,
                                       @Value("${database.days-threshold}") int daysThreshold) {
        this.processingHistoryRepository = processingHistoryRepository;
        this.daysThreshold = daysThreshold;
    }

    @DeleteMapping("/clear-all")
    public ResponseEntity<String> clearAllProcessingHistory() {
        processingHistoryRepository.deleteAll();
        return ResponseEntity.ok("Processing history cleared");
    }

    @DeleteMapping("/clear-old")
    public ResponseEntity<String> clearOldProcessingHistory() {
        LocalDateTime fiveDaysAgo = LocalDateTime.now().minusDays(daysThreshold);
        List<ProcessingHistory> toDelete = processingHistoryRepository.findByLastProcessedBefore(fiveDaysAgo);
        int count = toDelete.size();
        processingHistoryRepository.deleteAll(toDelete);
        return ResponseEntity.ok("Deleted " + count + " old records");
    }

}