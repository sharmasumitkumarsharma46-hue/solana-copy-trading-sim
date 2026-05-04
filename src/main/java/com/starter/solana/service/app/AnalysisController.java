package com.starter.solana.service.app;

import com.starter.solana.service.app.request.AnalysisRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;

@Slf4j
@RestController
@RequestMapping("/app")
public class AnalysisController {
    private final AnalysisService analysisService;

    public AnalysisController(AnalysisService analysisService) {
        this.analysisService = analysisService;
    }

    @PostMapping("/analyze")
    public void analyze(@RequestParam int loops,
                        @RequestParam int restInMinutes,
                        @RequestBody AnalysisRequest request) throws InterruptedException {
        executeAnalysisLoop(
                request.getType().getName(),
                loops,
                restInMinutes,
                () -> analysisService.analyze(request)
        );
    }

    private void executeAnalysisLoop(String analysisName,
                                     int loops,
                                     int restInMinutes,
                                     Runnable analysisTask) throws InterruptedException {
        Duration restDuration = Duration.ofMinutes(restInMinutes);
        log.info("Starting {} loop execution. Planned iterations: {}", analysisName, loops);

        for (int counter = 0; counter < loops; counter++) {
            ExecutionMetrics metrics = executeAndMeasure(analysisTask);
            logExecutionResults(analysisName, counter + 1, metrics, restInMinutes);
            
            if (counter < loops - 1)
                Thread.sleep(restDuration.toMillis());
        }

        log.info("Completed all {} iterations for {}", loops, analysisName);
    }

    private ExecutionMetrics executeAndMeasure(Runnable task) {
        long startTime = System.currentTimeMillis();
        task.run();
        long endTime = System.currentTimeMillis();
        return new ExecutionMetrics(startTime, endTime);
    }

    private void logExecutionResults(String analysisType, 
                                   int iteration, 
                                   ExecutionMetrics metrics, 
                                   int restInMinutes) {
        double executionTimeInMinutes = metrics.getExecutionTimeInMinutes();
        log.info("[{}] Loop {} executed in {} minutes", analysisType, iteration, executionTimeInMinutes);
        log.info("[{}] Resting for {} minutes", analysisType, restInMinutes);
    }

    private record ExecutionMetrics(long startTime, long endTime) {
        double getExecutionTimeInMinutes() {
            return (double) (endTime - startTime) / (60 * 1000);
        }
    }
}