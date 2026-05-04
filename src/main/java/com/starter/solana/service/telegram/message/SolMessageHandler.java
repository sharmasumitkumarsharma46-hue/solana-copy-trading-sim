package com.starter.solana.service.telegram.message;

import com.starter.solana.service.telegram.CompletableFutureManager;
import com.starter.solana.service.telegram.exception.SwaAnalysisErrorException;
import com.starter.solana.service.telegram.exception.SwaAnalysisMevBotErrorException;
import com.starter.solana.service.telegram.exception.SwaAnalysisZeroTxsErrorException;
import it.tdlight.client.SimpleTelegramClient;
import it.tdlight.jni.TdApi;
import lombok.extern.slf4j.Slf4j;

import java.util.Scanner;

@Slf4j
public class SolMessageHandler implements MessageHandler {
    private final int telegramClientId;
    private final SimpleTelegramClient client;
    private final CompletableFutureManager futureManager;
    private final long botChatId;

    public SolMessageHandler(int telegramClientId, SimpleTelegramClient client, CompletableFutureManager futureManager, long botChatId) {
        this.telegramClientId = telegramClientId;
        this.client = client;
        this.futureManager = futureManager;
        this.botChatId = botChatId;
    }

    @Override
    public void handleNewMessage(TdApi.UpdateNewMessage update) {
        if (update.message.chatId != botChatId) return;

        TdApi.MessageContent messageContent = update.message.content;
        if (!(messageContent instanceof TdApi.MessageText messageText)) return;

        String response = messageText.text.text;
        if (response != null && response.contains("Trading Analysis Results")) {
            futureManager.completeFuture(telegramClientId, response);
        }
        else if (response != null && response.contains("Analysis Error")) {
            if (response.contains("This is a MEV bot"))
                futureManager.completeFutureExceptionally(telegramClientId, new SwaAnalysisMevBotErrorException(response));
            else if (response.contains("No transactions found"))
                futureManager.completeFutureExceptionally(telegramClientId, new SwaAnalysisZeroTxsErrorException(response));
            else
                futureManager.completeFutureExceptionally(telegramClientId, new SwaAnalysisErrorException(response));
        }
    }

    //bardziej tylko update, ale zostawie na 2 sposoby
    @Override
    public void handleUpdateMessageContent(TdApi.UpdateMessageContent update) {
        if (update.chatId != botChatId) return;

        TdApi.MessageContent messageContent = update.newContent;
        if (!(messageContent instanceof TdApi.MessageText messageText)) return;

        String response = messageText.text.text;
        if (response != null && response.contains("Trading Analysis Results")) {
            futureManager.completeFuture(telegramClientId, response);
        }
        else if (response != null && response.contains("Analysis Error")) {
            if (response.contains("This is a MEV bot"))
                futureManager.completeFutureExceptionally(telegramClientId, new SwaAnalysisMevBotErrorException(response));
            else if (response.contains("No transactions found"))
                futureManager.completeFutureExceptionally(telegramClientId, new SwaAnalysisZeroTxsErrorException(response));
            else
                futureManager.completeFutureExceptionally(telegramClientId, new SwaAnalysisErrorException(response));
        }
    }

    @Override
    public void handleUpdateAuthorizationState(TdApi.UpdateAuthorizationState update) {
        TdApi.AuthorizationState authorizationState = update.authorizationState;
        if (authorizationState instanceof TdApi.AuthorizationStateWaitCode) {
            System.out.print("Put authorization code (from telegram): ");
            String code = new Scanner(System.in).nextLine();
            client.send(new TdApi.CheckAuthenticationCode(code));
        } else if (authorizationState instanceof TdApi.AuthorizationStateReady) {
            log.info("Bot with client {} is ready!", telegramClientId);
            log.warn("MAKE SURE U WAS RESET FILTERS TO DEFAULT SETTINGS IN SWA");
            log.warn("MAKE SURE U WAS RESET FILTERS TO DEFAULT SETTINGS IN SWA");
            log.warn("MAKE SURE U WAS RESET FILTERS TO DEFAULT SETTINGS IN SWA");
        }
    }
}