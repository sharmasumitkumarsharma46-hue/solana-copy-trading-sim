package com.starter.solana.service.rabbitmq.message;

import com.starter.solana.service.portfolio.finder.PortfolioFilterParams;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
public class PortfolioTaskMessage {
    private String id;
    private String walletAddress;
    private List<PortfolioFilterParams> portfolioFilterParamsList;
}
