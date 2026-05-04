package com.starter.solana.service.telegram.service;

import com.starter.solana.service.telegram.ClientType;
import com.starter.solana.service.telegram.CompletableFutureManager;
import com.starter.solana.service.telegram.TelegramClient;
import com.starter.solana.service.telegram.TelegramSimpClientFactory;
import com.starter.solana.service.telegram.config.TelegramConfig;
import com.starter.solana.service.telegram.message.GmgnMessageHandler;
import com.starter.solana.service.telegram.message.SolMessageHandler;
import it.tdlight.client.SimpleTelegramClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class BasicTelegramClientFactory {
    private final Long solBotId;
    private final Long gmgnBotId;
    private final TelegramSimpClientFactory telegramSimpClientFactory;
    private final TelegramConfig telegramConfig;
    private final CompletableFutureManager completableFutureManager;

    public BasicTelegramClientFactory(
            @Value("${telegram.bot.sol.id}") Long solBotId,
            @Value("${telegram.bot.gmgn.id}") Long gmgnBotId,
            TelegramSimpClientFactory telegramSimpClientFactory,
            TelegramConfig telegramConfig,
            CompletableFutureManager completableFutureManager) {
        this.solBotId = solBotId;
        this.gmgnBotId = gmgnBotId;
        this.telegramSimpClientFactory = telegramSimpClientFactory;
        this.telegramConfig = telegramConfig;
        this.completableFutureManager = completableFutureManager;
    }

    public TelegramClient createSolTelegramClient(int id) {
        return telegramConfig.getAccounts().stream()
                .filter(telegramAccountConfig -> telegramAccountConfig.getId() == id)
                .findFirst()
                .map(telegramAccountConfig -> {
                    SimpleTelegramClient simpleTelegramClient = telegramSimpClientFactory.createSimpleTelegramClient(telegramAccountConfig);
                    SolMessageHandler solMessageHandler = new SolMessageHandler(telegramAccountConfig.getId(), simpleTelegramClient, completableFutureManager, solBotId);
                    return new TelegramClient(telegramAccountConfig.getId(), ClientType.SWA, solBotId, solMessageHandler, simpleTelegramClient, completableFutureManager);
                })
                .orElseThrow(() -> new RuntimeException("Telegram account with id %s not found".formatted(id)));
    }

    public TelegramClient createGmgnTelegramClient(int id) {
        return telegramConfig.getAccounts().stream()
                .filter(telegramAccountConfig -> telegramAccountConfig.getId() == id)
                .findFirst()
                .map(telegramAccountConfig -> {
                    SimpleTelegramClient simpleTelegramClient = telegramSimpClientFactory.createSimpleTelegramClient(telegramAccountConfig);
                    GmgnMessageHandler gmgnMessageHandler = new GmgnMessageHandler(telegramAccountConfig.getId(), simpleTelegramClient, completableFutureManager, gmgnBotId);
                    return new TelegramClient(telegramAccountConfig.getId(), ClientType.GMGN, gmgnBotId, gmgnMessageHandler, simpleTelegramClient, completableFutureManager);
                })
                .orElseThrow(() -> new RuntimeException("Telegram account with id %s not found".formatted(id)));
    }

}