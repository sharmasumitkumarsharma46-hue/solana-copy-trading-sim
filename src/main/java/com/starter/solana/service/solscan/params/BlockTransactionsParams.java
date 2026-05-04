package com.starter.solana.service.solscan.params;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BlockTransactionsParams {
    private Long block;
    private Integer page;
    private PageSize page_size;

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
}
