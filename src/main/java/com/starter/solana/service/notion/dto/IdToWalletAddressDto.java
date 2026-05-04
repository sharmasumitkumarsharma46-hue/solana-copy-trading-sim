package com.starter.solana.service.notion.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class IdToWalletAddressDto {
    private String id;
    private String walletAddress;
}
