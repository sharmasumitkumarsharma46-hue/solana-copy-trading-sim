package com.starter.solana.service.telegram.service;

import com.starter.solana.service.analyzer.solSqueezer.CombinedFilterCriteria;
import com.starter.solana.service.telegram.TelegramClient;
import com.starter.solana.service.telegram.TelegramClientManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Service
@Slf4j
public class TelegramClientCreator {
    private final AutoscanTelegramClientFactory autoscanTelegramClientFactory;
    private final BasicTelegramClientFactory basicTelegramClientFactory;
    private final TelegramClientManager telegramClientManager;

    private final ConcurrentMap<Integer, TelegramClient> solTelegramClients = new ConcurrentHashMap<>();
    private final ConcurrentMap<Integer, TelegramClient> gmgnTelegramClients = new ConcurrentHashMap<>();
    private final ConcurrentMap<Integer, TelegramClient> solSqueezerAutoscanTelegramClients = new ConcurrentHashMap<>();

    public TelegramClientCreator(AutoscanTelegramClientFactory autoscanTelegramClientFactory, BasicTelegramClientFactory basicTelegramClientFactory, TelegramClientManager telegramClientManager) {
        this.autoscanTelegramClientFactory = autoscanTelegramClientFactory;
        this.basicTelegramClientFactory = basicTelegramClientFactory;
        this.telegramClientManager = telegramClientManager;
    }

    public void initializeSolClient(int id) {
        log.info("=== Initializing SOL client #{} - prepare to enter code ===", id);
        TelegramClient solClient = basicTelegramClientFactory.createSolTelegramClient(id);
        solClient.startBot();
        solTelegramClients.put(id, solClient);
        telegramClientManager.registerSolClient(solClient);
        log.info("SOL client #{} initialized", id);
    }

    public void initializeGmgnClient(int id) {
        log.info("=== Initializing GMGN client #{} - prepare to enter code ===", id);
        TelegramClient gmgnClient = basicTelegramClientFactory.createGmgnTelegramClient(id);
        gmgnClient.startBot();
        gmgnTelegramClients.put(id, gmgnClient);
        telegramClientManager.registerGmgnClient(gmgnClient);
        log.info("GMGN client #{} initialized", id);
    }

    public void initializeSolSqueezerAutoscanClient(int id, CombinedFilterCriteria combinedFilterCriteria) {
        log.info("=== Initializing SolSqueezer Autoscan client #{} - prepare to enter code ===", id);
        TelegramClient solSqueezerAutoscanClient = autoscanTelegramClientFactory.createSolSqueezerAutoscanTelegramClient(id, combinedFilterCriteria);
        solSqueezerAutoscanClient.startBot();
        solSqueezerAutoscanTelegramClients.put(id, solSqueezerAutoscanClient);
        telegramClientManager.registerSolSqueezerAutoscanClient(solSqueezerAutoscanClient);
        log.info("SolSqueezer Autoscan client #{} initialized", id);
    }

    public TelegramClient getSolClient(int id) {
        TelegramClient client = solTelegramClients.get(id);
        if (client == null)
            throw new IllegalStateException("SOL client #" + id + " has not been initialized yet");

        return client;
    }

    public TelegramClient getGmgnClient(int id) {
        TelegramClient client = gmgnTelegramClients.get(id);
        if (client == null)
            throw new IllegalStateException("GMGN client #" + id + " has not been initialized yet");

        return client;
    }

    public TelegramClient getSolSqueezerAutoscanClient(int id) {
        TelegramClient client = solSqueezerAutoscanTelegramClients.get(id);
        if (client == null)
            throw new IllegalStateException("SolSqueezer Autoscan client #" + id + " has not been initialized yet");

        return client;
    }

    public List<TelegramClient> getAllSolClients() {
        return new ArrayList<>(solTelegramClients.values());
    }

    public List<TelegramClient> getAllGmgnClients() {
        return new ArrayList<>(gmgnTelegramClients.values());
    }
}
