package com.starter.solana.service.helius.feesToRefactor;

import lombok.Data;

@Data
public class TransactionDetails {
    private String signature;
    private long timestamp;
    private String fromAddress;
    private String toAddress;
    private double amount;
    private String tokenAddress;
    private long fee;
    private long jitoFee;
    private long bloxFee;
    private TransactionType type;

    public enum TransactionType {
        BUY,
        SELL,
        OTHER
    }
}