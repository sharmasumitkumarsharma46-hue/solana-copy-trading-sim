package com.starter.solana.service.solscan.params;

import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccTransfersParams {
    private String address;
    private List<ActivityType> activity_type;
    private String token_account;
    private String from;
    private String to;
    private String token;
    private List<String> amount;
    private List<Long> block_time;
    private Boolean exclude_amount_zero;
    private Flow flow;
    private Integer page;
    private PageSize page_size;
    private SortBy sort_by;
    private SortOrder sort_order;

    @Getter
    public enum ActivityType {
        ACTIVITY_SPL_TRANSFER,
        ACTIVITY_SPL_BURN,
        ACTIVITY_SPL_MINT,
        ACTIVITY_SPL_CREATE_ACCOUNT
    }

    @Getter
    public enum Flow {
        IN("in"),
        OUT("out");

        private final String value;

        Flow(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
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

        public String getValue() {
            return value;
        }
    }
}