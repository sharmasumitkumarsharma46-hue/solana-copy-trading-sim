package com.starter.solana.service.solscan.params;

import lombok.*;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
public class WalletDefiActivitiesParams {
    private String address;
    private List<ActivityType> activity_type;
    private String from;
    private List<String> platform;
    private List<String> source;
    private String token;
    private List<Long> block_time;
    private Integer page;
    private PageSize page_size;
    private SortBy sort_by;
    private SortOrder sort_order;

    private WalletDefiActivitiesParams() {
    }

    @Getter
    public enum ActivityType {
        ACTIVITY_TOKEN_SWAP,
        ACTIVITY_AGG_TOKEN_SWAP,
        ACTIVITY_TOKEN_ADD_LIQ,
        ACTIVITY_TOKEN_REMOVE_LIQ,
        ACTIVITY_SPL_TOKEN_STAKE,
        ACTIVITY_SPL_TOKEN_UNSTAKE,
        ACTIVITY_SPL_TOKEN_WITHDRAW_STAKE,
        ACTIVITY_SPL_INIT_MINT
    }

    @Getter
    public enum PageSize {
        TEN(10),
        TWENTY(20),
        THIRTY(30),
        FORTY(40),
        SIXTY(60),
        HUNDRED(100);

        private final int value;

        PageSize(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }
    }

    @Getter
    public enum SortBy {
        BLOCK_TIME("block_time");

        private final String value;

        SortBy(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

    @Getter
    public enum SortOrder {
        ASC("asc"),
        DESC("desc");

        private final String value;

        SortOrder(String value) {
            this.value = value;
        }

    }
}