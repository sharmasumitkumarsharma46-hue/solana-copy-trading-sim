package com.starter.solana.service.solscan.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BlockTransactionsResponse {
    private boolean success;
    private TransactionData data;
    private Map<String, Object> metadata;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class TransactionData {
        private int total;
        private List<Transaction> transactions;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Transaction {
        private Long slot;
        private Long fee;
        private String status;
        private List<String> signer;
        private Long block_time;
        private String tx_hash;
        private List<ParsedInstruction> parsed_instructions;
        private List<String> program_ids;
        private String time;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ParsedInstruction {
        private String type;
        private String program;
        private String program_id;
    }
}