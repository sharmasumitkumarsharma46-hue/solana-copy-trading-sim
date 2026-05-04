package com.starter.solana.service.telegram.service;

import com.starter.solana.service.telegram.TelegramClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class SolWalletAnalyzer implements WalletAnalyzer {
    private final ThreadSpecificClientPool clientPool;

    public SolWalletAnalyzer(@Qualifier("solPool") ThreadSpecificClientPool clientPool) {
        this.clientPool = clientPool;
    }

    @Override
    public String analyze(String walletAddress) throws Exception {
        TelegramClient client = clientPool.getClientForCurrentThread();
        log.info("Using client {} for thread: {}", client.getId(), Thread.currentThread().getName());
        return client.sendMessage(walletAddress);
    }
}
