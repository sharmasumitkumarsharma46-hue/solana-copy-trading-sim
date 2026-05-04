package com.starter.solana.service.telegram;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

@Component
@Slf4j
public class CompletableFutureManager {
    private final Map<Integer, CompletableFuture<String>> futures = new ConcurrentHashMap<>();

    public CompletableFuture<String> createFuture(int clientId) {
        CompletableFuture<String> oldFuture = futures.get(clientId);
        if (oldFuture != null && !oldFuture.isDone()) {
            oldFuture.cancel(true);
        }

        CompletableFuture<String> newFuture = new CompletableFuture<>();
        futures.put(clientId, newFuture);
        log.info("Created future for client: {}", clientId);
        return newFuture;
    }

    public void completeFuture(int clientId, String result) {
        CompletableFuture<String> future = futures.get(clientId);
        if (future != null && !future.isDone()) {
            future.complete(result);
            futures.remove(clientId);
            log.info("Completed future for client: {}", clientId);
        }
    }

    public void completeFutureExceptionally(int clientId, Throwable throwable) {
        CompletableFuture<String> future = futures.get(clientId);
        if (future != null && !future.isDone()) {
            future.completeExceptionally(throwable);
            futures.remove(clientId);
            log.info("Completed future exceptionally for client: {}", clientId);
        }
    }

    public void cleanupFuture(int clientId) {
        futures.remove(clientId);
    }
}

