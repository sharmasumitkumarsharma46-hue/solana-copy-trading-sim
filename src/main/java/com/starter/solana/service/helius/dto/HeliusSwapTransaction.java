package com.starter.solana.service.helius.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class HeliusSwapTransaction {
    private String description;
    private String type;
    private String source;
    private Long fee;
    private String feePayer;
    private String signature;
    private Long slot;
    private Long timestamp;
    private List<TokenTransfer> tokenTransfers;
    private List<NativeTransfer> nativeTransfers;
    private List<AccountData> accountData;
    private Object transactionError; // null lub moemy stworzy osobn klas jeli potrzebne
    private List<Instruction> instructions;
    private Events events;
}