package com.starter.solana.service.rabbitmq;

import com.starter.solana.service.telegram.service.WalletAnalysisOrchestrator;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/queue")
@RequiredArgsConstructor
public class QueueController {

    private final MessageProducer messageProducer;

    private final WalletAnalysisOrchestrator walletAnalysisOrchestrator;

    @PostMapping("/swa/batch")
    public void addWalletsToPortfolioQueue(@RequestBody List<String> walletAddresses, @RequestParam boolean shouldPrefilter) {
        for (String walletAddress : walletAddresses) {
            if (shouldPrefilter) {
                walletAnalysisOrchestrator.queueSolAnalysis(walletAddress);
            }
            else {
                messageProducer.addToQueueSolAnalysis(walletAddress);
            }
        }
    }

}
