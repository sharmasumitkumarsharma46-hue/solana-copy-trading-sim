package com.starter.solana.service.dbot.wallet.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Wallet {
    private String id;
    private String name;
    private String type;
    private String address;
}