package com.starter.solana.service.rabbitmq.message;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class SolTaskMessage {
    private String id;
    private String walletAddress;
}