package com.starter.solana.service.helius.feesToRefactor.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AccountData {
    private String account;
    private long nativeBalanceChange;
//    private List<TokenBalanceChange> tokenBalanceChanges;
}
