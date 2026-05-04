package com.starter.solana.service.simulator.strategies;

import com.starter.solana.service.simulator.SimulatorService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class MultiLevelStrategy implements TradingStrategy {
    @Override
    public String getName() {
        return "MultiLevel";
    }

    @Override
    public List<SimulatorService.SimulationParams> getParameters() {
        List<SimulatorService.SimulationParams> params = new ArrayList<>();

        // Definiujemy zakresy dla kadego poziomu
        double[] firstTpPercentages = {0.1, 0.15, 0.2, 0.25, 0.3};
        double[] secondTpPercentages = {0.3, 0.4, 0.5, 0.6, 0.7};
        double[] thirdTpPercentages = {0.7, 1.0, 1.5, 2.0, 2.5};

        // Definiujemy podziay portfolio tak, eby zawsze sumoway si do 1.0
        double[][] portfolioSplits = {
                {0.2, 0.3, 0.5},  // 20%-30%-50%
                {0.3, 0.4, 0.3},  // 30%-40%-30%
                {0.4, 0.3, 0.3},  // 40%-30%-30%
                {0.25, 0.25, 0.5}, // 25%-25%-50%
                {0.5, 0.25, 0.25}, // 50%-25%-25%
                {0.33, 0.33, 0.34}, // okoo 33%-33%-34%
        };

        double[] slValues = {0.1, 0.15, 0.2, 0.25, 0.3, 0.35, 0.4, 0.45, 0.5};
        int[] timeWindows = {3000 * 15}; // 3000 candles * 15 sec = 12.5 hours

        // Generujemy wszystkie moliwe kombinacje
        for (double sl : slValues) {
            for (int timeWindow : timeWindows) {
                for (double firstTp : firstTpPercentages) {
                    for (double secondTp : secondTpPercentages) {
                        for (double thirdTp : thirdTpPercentages) {
                            // Sprawdzamy, czy poziomy TP s w prawidowej kolejnoci
                            if (firstTp < secondTp && secondTp < thirdTp) {
                                for (double[] portfolioSplit : portfolioSplits) {
                                    List<SimulatorService.SimulationParams.TakeProfitLevel> levels = Arrays.asList(
                                            SimulatorService.SimulationParams.TakeProfitLevel.builder()
                                                    .percentage(firstTp)
                                                    .portfolioPercentage(portfolioSplit[0])
                                                    .build(),
                                            SimulatorService.SimulationParams.TakeProfitLevel.builder()
                                                    .percentage(secondTp)
                                                    .portfolioPercentage(portfolioSplit[1])
                                                    .build(),
                                            SimulatorService.SimulationParams.TakeProfitLevel.builder()
                                                    .percentage(thirdTp)
                                                    .portfolioPercentage(portfolioSplit[2])
                                                    .build()
                                    );

                                    params.add(SimulatorService.SimulationParams.builder()
                                            .takeProfitLevels(levels)
                                            .stopLoss(sl)
                                            .timeWindowSeconds(timeWindow)
                                            .build());
                                }
                            }
                        }
                    }
                }
            }
        }

        return params;
    }

    @Override
    public String getDescription() {
        return "Multi-level strategy with pre-defined portfolio splits";
    }
}