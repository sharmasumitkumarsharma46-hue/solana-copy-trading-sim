package com.starter.solana.service.telegram;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Service
@Slf4j
public class TelegramClientManager {
    private final ConcurrentMap<Integer, Boolean> gmgnClientBusy = new ConcurrentHashMap<>();
    private final ConcurrentMap<Integer, Boolean> solClientBusy = new ConcurrentHashMap<>();
    private final ConcurrentMap<Integer, Boolean> solSqueezerClientBusy = new ConcurrentHashMap<>();

    public void registerGmgnClient(TelegramClient client) {
        gmgnClientBusy.put(client.getId(), false);
    }
    public void registerSolClient(TelegramClient client) {
        solClientBusy.put(client.getId(), false);
    }
    public void registerSolSqueezerAutoscanClient(TelegramClient client) {solSqueezerClientBusy.put(client.getId(), false);}

}