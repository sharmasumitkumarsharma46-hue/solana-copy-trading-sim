package com.starter.solana.service.solscan.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WalletTokenAccountsResponse {
    private boolean success;
    private List<TokenData> data;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class TokenData {
        private String token_account;
        private String token_address;
        private BigInteger amount;
        private int token_decimals;
        private String owner;
    }
}
