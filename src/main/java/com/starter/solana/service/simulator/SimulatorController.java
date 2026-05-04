package com.starter.solana.service.simulator;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/simulator")
@Slf4j
public class SimulatorController {
    private final SimulatorStrategies simulatorStrategies;

    public SimulatorController(SimulatorStrategies simulatorStrategies) {
        this.simulatorStrategies = simulatorStrategies;
    }

     @PostMapping("/simulate/tp-sl")
     public List<SimulatorService.SimulationResult> simulateMultipleStrategiesTpSl(@RequestParam String walletAddress, @RequestParam int orderLimit) {
         return simulatorStrategies.simulateMultipleStrategiesSortedByRoi(walletAddress, orderLimit);
     }

    @PostMapping("/simulate/trailing-sl")
    public List<SimulatorService.SimulationResult> simulateMultipleStrategiesTrailingSl(@RequestParam String walletAddress, @RequestParam int orderLimit) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}