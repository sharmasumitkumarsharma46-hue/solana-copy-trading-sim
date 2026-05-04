package com.starter.solana.service.dbot.task.linked;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class LinkedTasksRequest {
    private String taskName;
    private String copyingWalletAddress;
    private List<String> copiedWalletAddress;
    private double buyFee;
    private double sellFee;
}
