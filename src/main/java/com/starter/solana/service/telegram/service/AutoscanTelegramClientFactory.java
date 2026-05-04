package com.starter.solana.service.telegram.service;

import com.starter.solana.service.analyzer.solSqueezer.CombinedFilterCriteria;
import com.starter.solana.service.analyzer.solSqueezer.SolSqueezerService;
import com.starter.solana.service.telegram.ClientType;
import com.starter.solana.service.telegram.CompletableFutureManager;
import com.starter.solana.service.telegram.TelegramClient;
import com.starter.solana.service.telegram.TelegramSimpClientFactory;
import com.starter.solana.service.telegram.config.TelegramConfig;
import com.starter.solana.service.telegram.message.SolSqueezerAutoscanHandler;
import it.tdlight.client.SimpleTelegramClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AutoscanTelegramClientFactory {
    private final Long solSqueezerAutoscanBotId;
    private final TelegramSimpClientFactory telegramSimpClientFactory;
    private final TelegramConfig telegramConfig;
    private final CompletableFutureManager completableFutureManager;
    private final WalletAnalysisOrchestrator walletAnalysisOrchestrator;
    private final SolSqueezerService solSqueezerService;

    public AutoscanTelegramClientFactory(@Value("${telegram.bot.solsqueezer.autoscan.id}") Long solSqueezerAutoscanBotId,
                                         TelegramSimpClientFactory telegramSimpClientFactory,
                                         TelegramConfig telegramConfig,
                                         CompletableFutureManager completableFutureManager,
                                         WalletAnalysisOrchestrator walletAnalysisOrchestrator,
                                         SolSqueezerService solSqueezerService)
    {
        this.solSqueezerAutoscanBotId = solSqueezerAutoscanBotId;
        this.telegramSimpClientFactory = telegramSimpClientFactory;
        this.telegramConfig = telegramConfig;
        this.completableFutureManager = completableFutureManager;
        this.walletAnalysisOrchestrator = walletAnalysisOrchestrator;
        this.solSqueezerService = solSqueezerService;
    }

    public TelegramClient createSolSqueezerAutoscanTelegramClient(int id, CombinedFilterCriteria combinedFilterCriteria) {
        return telegramConfig.getAccounts().stream()
                .filter(telegramAccountConfig -> telegramAccountConfig.getId() == id)
                .findFirst()
                .map(telegramAccountConfig -> {
                    SimpleTelegramClient simpleTelegramClient = telegramSimpClientFactory.createSimpleTelegramClient(telegramAccountConfig);
                    SolSqueezerAutoscanHandler solSqueezerAutoscanHandler = SolSqueezerAutoscanHandler.builder()
                            .client(simpleTelegramClient)
                            .futureManager(completableFutureManager)
                            .botChatId(solSqueezerAutoscanBotId)
                            .walletAnalysisOrchestrator(walletAnalysisOrchestrator)
                            .service(solSqueezerService)
                            .solSqueezerAnalysisFilterCriteriaList(combinedFilterCriteria.getSolSqueezerCriteria())
                            .smartMoneyAnalysisFilterCriteriaList(combinedFilterCriteria.getGmgnCriteria())
                            .build();

                    return new TelegramClient(telegramAccountConfig.getId(), ClientType.SOL_SQUEEZER_AUTOSCAN, solSqueezerAutoscanBotId, solSqueezerAutoscanHandler, simpleTelegramClient, completableFutureManager);
                })
                .orElseThrow(() -> new RuntimeException("Telegram account with id %s not found".formatted(id)));

    }

}
