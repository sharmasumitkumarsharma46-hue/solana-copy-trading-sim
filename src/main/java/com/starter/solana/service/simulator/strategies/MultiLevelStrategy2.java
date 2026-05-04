//package com.starter.solana.service.simulator.strategies;
//
//import com.starter.solana.service.simulator.SimulatorService;
//import org.springframework.stereotype.Service;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.List;
//
//@Service
//public class MultiLevelStrategy2 implements TradingStrategy {
//    @Override
//    public String getName() {
//        return "MultiLevel";
//    }
//
//    @Override
//    public List<SimulatorService.SimulationParams> getParameters() {
//        List<SimulatorService.SimulationParams> params = new ArrayList<>();
//
//        // Przykadowa konfiguracja z wieloma poziomami TP
//        List<SimulatorService.SimulationParams.TakeProfitLevel> levels1 = Arrays.asList(
//            SimulatorService.SimulationParams.TakeProfitLevel.builder()
//                .percentage(0.2) // 20% zysku
//                .portfolioPercentage(0.3) // sprzedaj 30% pozycji
//                .build(),
//            SimulatorService.SimulationParams.TakeProfitLevel.builder()
//                .percentage(0.5) // 50% zysku
//                .portfolioPercentage(0.4) // sprzedaj kolejne 40% pozycji
//                .build(),
//            SimulatorService.SimulationParams.TakeProfitLevel.builder()
//                .percentage(1.0) // 100% zysku
//                .portfolioPercentage(0.3) // sprzedaj pozostae 30%
//                .build()
//        );
//
//        double[] slValues = {0.1, 0.15, 0.2};
//
//        for (double sl : slValues) {
//            params.add(SimulatorService.SimulationParams.builder()
//                .takeProfitLevels(levels1)
//                .stopLoss(sl)
//                .timeWindowSeconds(3000)
//                .build());
//        }
//
//        return params;
//    }
//
//    @Override
//    public String getDescription() {
//        return "Strategy with multiple take profit levels";
//    }
//}