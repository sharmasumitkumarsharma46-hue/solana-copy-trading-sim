package com.starter.solana.service.dbot.task.linked.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StopGroup {
    private Double pricePercent;
    private Double amountPercent;
}