package com.starter.solana.service.solscan.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransferResponse {
    private boolean success;
    private List<TransferData> data;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TransferData {
        private Long block_id;
        private String trans_id;
        private Long block_time;
        private String time;
        private String activity_type;
        private String from_address;
        private String to_address;
        private String token_address;
        private Integer token_decimals;
        private Long amount;
        private String flow;
    }
}