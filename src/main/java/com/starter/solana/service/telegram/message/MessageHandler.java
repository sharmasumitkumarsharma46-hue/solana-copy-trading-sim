package com.starter.solana.service.telegram.message;

import it.tdlight.jni.TdApi;

public interface MessageHandler {
    void handleNewMessage(TdApi.UpdateNewMessage update);
    void handleUpdateMessageContent(TdApi.UpdateMessageContent update);
    void handleUpdateAuthorizationState(TdApi.UpdateAuthorizationState update);
}