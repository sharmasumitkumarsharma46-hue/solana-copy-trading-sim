package com.starter.solana.service.simulator.strategies;

import com.starter.solana.service.simulator.SimulatorService;

import java.util.List;

public interface TradingStrategy {
    String getName();
    List<SimulatorService.SimulationParams> getParameters();
    String getDescription();
}