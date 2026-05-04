package com.starter.solana.service.helius.feesToRefactor.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {
    private String description;
    private String type;
    private String source;
    private long fee;
    private String feePayer;
    private String signature;
    private long slot;
    private long timestamp;
    private List<TokenTransfer> tokenTransfers;
    private List<NativeTransfer> nativeTransfers;
    private List<AccountData> accountData;
}