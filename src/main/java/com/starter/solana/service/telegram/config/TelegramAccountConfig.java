package com.starter.solana.service.telegram.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TelegramAccountConfig {
    private int id;
    private int apiId;
    private String apiHash;
    private String phoneNumber;
}