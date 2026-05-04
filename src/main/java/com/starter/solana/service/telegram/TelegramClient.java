package com.starter.solana.service.telegram;

import com.starter.solana.service.telegram.message.MessageHandler;
import it.tdlight.Init;
import it.tdlight.Log;
import it.tdlight.Slf4JLogMessageHandler;
import it.tdlight.client.SimpleTelegramClient;
import it.tdlight.jni.TdApi;
import it.tdlight.util.UnsupportedNativeLibraryException;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

@Slf4j
public class TelegramClient {
    @Getter
    private final int id;
    @Getter
    private final ClientType clientType;
    private boolean isRunning = false;
    private Thread botThread;
    private Long chatBotId;
    private SimpleTelegramClient client;
    private CompletableFutureManager futureManager;
    private MessageHandler messageHandler;
    private final Object messageLock = new Object();


    public TelegramClient(int id,
                          ClientType clientType,
                          Long chatBotId,
                          MessageHandler messageHandler,
                          SimpleTelegramClient simpleTelegramClient,
                          CompletableFutureManager completableFutureManager)
    {
        this.id = id;
        this.chatBotId = chatBotId;
        this.messageHandler = messageHandler;
        this.client = simpleTelegramClient;
        this.futureManager = completableFutureManager;
        this.clientType = clientType;
    }

    public void startBot() {
        if (isRunning) {
            log.warn("Bot is already running. Skipping startBot().");
            return;
        }

        isRunning = true;
        botThread = new Thread(this::runBot);
        botThread.start();
    }

    public void stopBot()  {
        try {
            if (client != null) {
                client.sendClose();
                client.close();
            }
            isRunning = false;
        } catch (Exception e) {
            log.error("Error stopping Telegram bot", e);
        }
    }

    private void runBot() {
        int maxRetries = 3;
        int retryCount = 0;

        while (isRunning && retryCount < maxRetries) {
            try {
                initTDLib();
                registerUpdateHandlers(messageHandler);
                startHeartbeatThread();

                while (isRunning)
                    Thread.sleep(1000);

            }
            catch (Exception e) {
                log.error("Error running Telegram bot (attempt {}/{})", retryCount + 1, maxRetries, e);
                retryCount++;

                if (retryCount < maxRetries) {
                    log.info("Attempting to restart bot in 5 seconds...");
                    try {
                        Thread.sleep(5000);
                    }
                    catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
        }
        isRunning = false;
    }

    private void initTDLib() throws UnsupportedNativeLibraryException {
        Init.init();
        Log.setLogMessageHandler(1, new Slf4JLogMessageHandler());
    }

    private void registerUpdateHandlers(MessageHandler messageHandler) {
        client.addUpdateHandler(TdApi.UpdateNewMessage.class, messageHandler::handleNewMessage);
        client.addUpdateHandler(TdApi.UpdateMessageContent.class, messageHandler::handleUpdateMessageContent);
        client.addUpdateHandler(TdApi.UpdateAuthorizationState.class, messageHandler::handleUpdateAuthorizationState);
    }

    public void sendSimpleMessage(String content) {
        sendMessageToChat(chatBotId, content);
    }

    public String sendMessage(String content) throws Exception {
        synchronized (messageLock) {
            CompletableFuture<String> future = futureManager.createFuture(id);
            sendMessageToChat(chatBotId, content);
            try {
                return future.get(120, TimeUnit.SECONDS);
            }
            finally {
                if (!future.isDone()) {
                    future.cancel(true);
                }
                futureManager.cleanupFuture(id);
            }
        }
    }

    private synchronized void sendMessageToChat(long chatId, String text) {
        TdApi.SendMessage request = new TdApi.SendMessage();
        request.chatId = chatId;
        request.inputMessageContent = new TdApi.InputMessageText(new TdApi.FormattedText(text, null), new TdApi.LinkPreviewOptions(), true);

        client.send(request, result -> {
            if (result.isError()) {
                System.err.println("Failed to send message: " + result.getError());
            } else {
                log.info("Message sent successfully to {} bot: {}", chatId, text);
            }
        });
    }

    private void startHeartbeatThread() {
        Thread heartbeatThread = new Thread(() -> {
            while (isRunning) {
                try {
                    client.send(new TdApi.GetMe(), result -> {
                        if (result.isError()) {
                            log.error("Heartbeat failed: {}", result.getError());
                            restartBot();
                        }
                    });

                    Thread.sleep(30000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });
        heartbeatThread.setDaemon(true);
        heartbeatThread.start();
    }

    private void restartBot() {
        try {
            stopBot();
            Thread.sleep(5000);
            startBot();
        } catch (Exception e) {
            log.error("Error during bot restart", e);
        }
    }

}
