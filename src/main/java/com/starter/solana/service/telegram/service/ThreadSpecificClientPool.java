package com.starter.solana.service.telegram.service;

import com.starter.solana.service.telegram.ClientType;
import com.starter.solana.service.telegram.TelegramClient;
import com.starter.solana.service.telegram.exception.NoAvailableClientException;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Slf4j
public class ThreadSpecificClientPool {
    private final Map<String, List<TelegramClient>> clientsByThreadName = new ConcurrentHashMap<>();
    private final Map<String, AtomicInteger> clientRotationIndexes = new ConcurrentHashMap<>();
    private final AtomicInteger globalClientIndex = new AtomicInteger(0);
    private final TelegramClientCreator clientCreator;
    private final int clientsPerThread;
    private final ClientType clientType;

    public ThreadSpecificClientPool(TelegramClientCreator clientCreator, int clientsPerThread, ClientType clientType) {
        this.clientCreator = clientCreator;
        this.clientsPerThread = clientsPerThread;
        this.clientType = clientType;;
    }

    public synchronized TelegramClient getClientForCurrentThread() throws NoAvailableClientException {
        String threadName = Thread.currentThread().getName();
        List<TelegramClient> threadClients = clientsByThreadName.computeIfAbsent(threadName, this::createClientsForThread);
        return getNextClientForThread(threadName, threadClients);
    }

    private List<TelegramClient> createClientsForThread(String threadName) {
        List<TelegramClient> availableClients = switch (clientType) {
            case GMGN -> clientCreator.getAllGmgnClients();
            case SWA -> clientCreator.getAllSolClients();
            case SOL_SQUEEZER_AUTOSCAN -> throw new UnsupportedOperationException("Client type " + clientType + " is not supported");
        };

        if (availableClients.isEmpty()) {
            throw new NoAvailableClientException(clientType);
        }

        int startIndex = globalClientIndex.getAndAdd(clientsPerThread);
        if (startIndex >= availableClients.size()) {
            throw new NoAvailableClientException(clientType);
        }

        int endIndex = Math.min(startIndex + clientsPerThread, availableClients.size());
        List<TelegramClient> assignedClients = availableClients.subList(startIndex, endIndex);

        log.info("Thread {}: assigned clients {}", threadName,
                assignedClients.stream()
                        .map(TelegramClient::getId)
                        .collect(Collectors.toList()));

        return assignedClients;
    }

    private TelegramClient getNextClientForThread(String threadName, List<TelegramClient> clients) {
        AtomicInteger rotationIndex = clientRotationIndexes.computeIfAbsent(
                threadName,
                k -> new AtomicInteger(0)
        );

        int nextIndex = rotationIndex.getAndUpdate(
                current -> (current + 1) % clients.size()
        );

        TelegramClient selectedClient = clients.get(nextIndex);
        log.info("Thread {}: using client {} (rotation {})",
                threadName, selectedClient.getId(), nextIndex);

        return selectedClient;
    }
}

