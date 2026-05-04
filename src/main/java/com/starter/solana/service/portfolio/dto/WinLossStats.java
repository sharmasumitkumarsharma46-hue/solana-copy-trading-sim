package com.starter.solana.service.portfolio.dto;

public record WinLossStats(
    double averageWin,
    double averageLoss,
    double medianWin,
    double medianLoss
) {}