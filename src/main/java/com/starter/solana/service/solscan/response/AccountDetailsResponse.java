package com.starter.solana.service.solscan.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountDetailsResponse {
    private boolean success;
    private AccountData data;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class AccountData {
        private String account;
        private BigInteger lamports;
        private String type;
        private boolean executable;
        private String owner_program;
        private BigInteger rent_epoch;
        private boolean is_oncurve;
    }
}