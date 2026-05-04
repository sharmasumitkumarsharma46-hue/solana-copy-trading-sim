package com.starter.solana.service.solscan.params;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class WalletTokenAccountsParams {

    private String address;
    private TokenType type;
    private int page;
    private PageSize pageSize;
    private boolean hideZero;

    public enum TokenType {
        TOKEN,
        NFT
    }

    public enum PageSize {
        TEN(10),
        TWENTY(20),
        THIRTY(30),
        FORTY(40);

        private final int value;

        PageSize(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }
    }
}