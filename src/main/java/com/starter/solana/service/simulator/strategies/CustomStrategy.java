//package com.starter.solana.service.simulator.strategies;
//
//import com.starter.solana.service.simulator.SimulatorService;
//import org.springframework.stereotype.Service;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Service
//public class CustomStrategy implements TradingStrategy {
//
//    @Override
//    public String getName() {
//        return "Custom";
//    }
//
//    @Override
//    public List<SimulatorService.SimulationParams> getParameters() {
//        List<SimulatorService.SimulationParams> params = new ArrayList<>();
//        double[] tpValues = {0.5, 0.75, 0.8, 0.9, 1.0, 1.25, 1.5, 1.75, 2.0, 2.5, 3.0};
//        double[] slValues = {0.1, 0.2, 0.25, 0.3, 0.5, 0.75, 1.0};
//
//        for (double tp : tpValues) {
//            for (double sl : slValues) {
//                if (tp > sl) {
//                    params.add(SimulatorService.SimulationParams.builder()
//                        .takeProfit(tp)
//                        .stopLoss(sl)
//                        .timeWindowSeconds(3000)
//                        .build());
//                }
//            }
//        }
//        return params;
//    }
//
//    @Override
//    public String getDescription() {
//        return "Custom strategy testing multiple TP/SL combinations";
//    }
//}