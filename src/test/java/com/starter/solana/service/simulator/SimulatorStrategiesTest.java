package com.starter.solana.service.simulator;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SimulatorStrategiesTest {
    @Autowired
    SimulatorStrategies simulatorStrategies;

    @Test
    void simulateMultipleStrategies() {
        String walletAddress = "H4g9p6t4CEAwGhv1jnQfytnT8MfsSz4NkjtjrEYCH9is";
        int limit = 300;

        List<SimulatorService.SimulationResult> simulationResults = simulatorStrategies.simulateMultipleStrategiesSortedByRoi(walletAddress, limit);

        assertNotNull(simulationResults);
        System.out.println(simulationResults);

        System.out.println("wait");
    }
}