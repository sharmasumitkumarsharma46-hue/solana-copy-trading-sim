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
public class WalletDefiActivityResponse {
    private boolean success;
    private List<ActivityData> data;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ActivityData {
        private Long block_id;
        private String trans_id;
        private Long block_time;
        private String activity_type;
        private String from_address;
        private List<String> sources;
        private List<String> platform;
        private RouterInfo routers;
        private Double value;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RouterInfo {
        private String token1;
        private Integer token1_decimals;
        private Long amount1;
        private String token2;
        private Integer token2_decimals;
        private Long amount2;
        private List<ChildRouter> child_routers;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ChildRouter {
        private String token1;
        private Integer token1_decimals;
        private String amount1;
        private String token2;
        private Integer token2_decimals;
        private String amount2;
    }
}
