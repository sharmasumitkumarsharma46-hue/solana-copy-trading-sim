package com.starter.solana.service.telegram.message;

import com.starter.solana.service.analyzer.gmgn.SmartMoneyAnalysisFilterCriteria;
import com.starter.solana.service.analyzer.solSqueezer.SolSqueezerAnalysis;
import com.starter.solana.service.analyzer.solSqueezer.SolSqueezerAnalysisFilterCriteria;
import com.starter.solana.service.analyzer.solSqueezer.SolSqueezerAnalysisParser;
import com.starter.solana.service.analyzer.solSqueezer.SolSqueezerService;
import com.starter.solana.service.telegram.CompletableFutureManager;
import com.starter.solana.service.telegram.service.WalletAnalysisOrchestrator;
import it.tdlight.client.SimpleTelegramClient;
import it.tdlight.jni.TdApi;
import lombok.Builder;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Scanner;

@Slf4j
@Builder
public class SolSqueezerAutoscanHandler implements MessageHandler {
    private final SimpleTelegramClient client;
    private final CompletableFutureManager futureManager;
    private final long botChatId;
    private final WalletAnalysisOrchestrator walletAnalysisOrchestrator;
    private final SolSqueezerService service;
    private final List<SolSqueezerAnalysisFilterCriteria> solSqueezerAnalysisFilterCriteriaList;
    private final List<SmartMoneyAnalysisFilterCriteria> smartMoneyAnalysisFilterCriteriaList;

    public SolSqueezerAutoscanHandler(SimpleTelegramClient client, CompletableFutureManager futureManager, long botChatId, WalletAnalysisOrchestrator walletAnalysisOrchestrator, SolSqueezerService service, List<SolSqueezerAnalysisFilterCriteria> solSqueezerAnalysisFilterCriteriaList, List<SmartMoneyAnalysisFilterCriteria> smartMoneyAnalysisFilterCriteriaList) {
        this.client = client;
        this.futureManager = futureManager;
        this.botChatId = botChatId;
        this.walletAnalysisOrchestrator = walletAnalysisOrchestrator;
        this.service = service;
        this.solSqueezerAnalysisFilterCriteriaList = solSqueezerAnalysisFilterCriteriaList;
        this.smartMoneyAnalysisFilterCriteriaList = smartMoneyAnalysisFilterCriteriaList;
    }

    @Override
    public void handleNewMessage(TdApi.UpdateNewMessage update) {
        if (update.message.chatId != botChatId) return;

        TdApi.MessageContent messageContent = update.message.content;
        if (messageContent instanceof TdApi.MessageDocument messageText && messageText.caption.text.contains("Balance")) {
            SolSqueezerAnalysis parse = SolSqueezerAnalysisParser.parse(messageText.caption.text + messageText.caption.entities[2]);
            if (service.isMatchesCriteria(parse, solSqueezerAnalysisFilterCriteriaList)){
                log.info("Znaleziono portfel speniajcy kryteria: {}", parse.getWalletAddress());
                walletAnalysisOrchestrator.queueGmgnTelegramAnalysis(parse.getWalletAddress(), smartMoneyAnalysisFilterCriteriaList);
            }
        }
    }

    @Override
    public void handleUpdateMessageContent(TdApi.UpdateMessageContent update) {
    }

    @Override
    public void handleUpdateAuthorizationState(TdApi.UpdateAuthorizationState update) {
        TdApi.AuthorizationState authorizationState = update.authorizationState;
        if (authorizationState instanceof TdApi.AuthorizationStateWaitCode) {
            System.out.print("Enter authentication code: ");
            String code = new Scanner(System.in).nextLine();
            client.send(new TdApi.CheckAuthenticationCode(code));
        } else if (authorizationState instanceof TdApi.AuthorizationStateReady) {
            log.info("SolSqueezer Autoscan Bot is ready!");
        }
    }
}
