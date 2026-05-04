package com.starter.solana.service.rabbitmq.consumer;

import com.starter.solana.service.analyzer.gmgn.SmartMoneyAnalysisService;
import com.starter.solana.service.analyzer.sol.TradingAnalysis;
import com.starter.solana.service.analyzer.sol.TradingAnalysisService;
import com.starter.solana.service.rabbitmq.MessageProducer;
import com.starter.solana.service.telegram.exception.NoAvailableClientException;
import com.starter.solana.service.telegram.exception.SwaAnalysisErrorException;
import com.starter.solana.service.telegram.exception.SwaAnalysisMevBotErrorException;
import com.starter.solana.service.rabbitmq.message.GmgnTelegramTaskMessage;
import com.starter.solana.service.rabbitmq.message.SolTaskMessage;
import com.starter.solana.service.telegram.exception.SwaAnalysisZeroTxsErrorException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeoutException;

@Service
@Slf4j
public class TelegramConsumer {
    private final SmartMoneyAnalysisService smartMoneyAnalysisService;
    private final TradingAnalysisService tradingAnalysisService;
    private final MessageProducer messageProducer;

    public TelegramConsumer(SmartMoneyAnalysisService smartMoneyAnalysisService, TradingAnalysisService tradingAnalysisService, MessageProducer messageProducer) {
        this.smartMoneyAnalysisService = smartMoneyAnalysisService;
        this.tradingAnalysisService = tradingAnalysisService;
        this.messageProducer = messageProducer;
    }

    @RabbitListener(queues = "${rabbitmq.queue.name.gmgn-telegram}", concurrency = "5")
    public void processGmgnTelegramAnalysis(GmgnTelegramTaskMessage task) throws InterruptedException {
        try {
            log.info("Thread: {}, Container: {}, Channel: {}",
                    Thread.currentThread().getName(),
                    this.getClass().getName(),
                    task.getId());

            log.info("Processing task GMGN: {}", task.getId());

            if (smartMoneyAnalysisService.isMatchesCriteria(task.getWalletAddress(), task.getSmartMoneyAnalysisFilterCriteriaList()))
                messageProducer.addToQueueSolAnalysis(task.getWalletAddress());

            log.info("Task GMGN completed: {}", task.getId());
        }
        catch (NoAvailableClientException e){
            log.info("Add task {} again to queue", task.getId());
            messageProducer.addToQueueGmgnTelegramAnalysis(task.getWalletAddress(), task.getSmartMoneyAnalysisFilterCriteriaList());
            Thread.sleep(10000);
        }
        catch (TimeoutException e) {
            log.error("Timeout exception while analysis GMGN: {}", task.getId(), e);
            messageProducer.addToQueueGmgnTelegramAnalysis(task.getWalletAddress(), task.getSmartMoneyAnalysisFilterCriteriaList());
        }
        catch (Exception e) {
            log.error("Error while analysis GMGN: {}", task.getId(), e);
        }
    }

    @RabbitListener(queues = "${rabbitmq.queue.name.sol}", concurrency = "1", containerFactory = "rabbitListenerContainerFactory")
    public void processSolAnalysis(SolTaskMessage task) throws InterruptedException {
        try {
            log.info("Thread: {}, Container: {}, Channel: {}",
                    Thread.currentThread().getName(),
                    this.getClass().getName(),
                    task.getId());

            log.info("Processing task SOL: {}", task.getId());

            TradingAnalysis tradingAnalysis = tradingAnalysisService.analyzeWallet(task.getWalletAddress());

            tradingAnalysisService.saveTradingAnalysis(tradingAnalysis);

            log.info("Task SOL completed: {}", task.getId());
        }
        catch (NoAvailableClientException e){
            log.info("Add task {} again to queue", task.getId());
            messageProducer.addToQueueSolAnalysis(task.getWalletAddress());
            Thread.sleep(10000);
        }
        catch (SwaAnalysisMevBotErrorException e){
            log.error("Error exception, detected MEV bot while analysis SWA task: {}", task.getId(), e);
        }
        catch (SwaAnalysisZeroTxsErrorException e){
            log.error("Error exception, detected service unavailable while analysis SWA task: {}", task.getId(), e);
            messageProducer.addToQueueSolAnalysis(task.getWalletAddress());
        }
        catch (SwaAnalysisErrorException e){
            log.error("Error exception while analysis SWA task: {}", task.getId(), e);
        }
        catch (TimeoutException e) {
            log.error("Timeout exception while analysis SWA task: {}", task.getId(), e);
            messageProducer.addToQueueSolAnalysis(task.getWalletAddress());
        }
        catch (Exception e) {
            log.error("Error while analysis SOL: {}", task.getId(), e);
        }
    }
}
