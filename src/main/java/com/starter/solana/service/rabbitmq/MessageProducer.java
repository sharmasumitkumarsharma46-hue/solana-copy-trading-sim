package com.starter.solana.service.rabbitmq;

import com.starter.solana.service.analyzer.gmgn.SmartMoneyAnalysisFilterCriteria;
import com.starter.solana.service.portfolio.finder.PortfolioFilterParams;
import com.starter.solana.service.rabbitmq.message.PortfolioTaskMessage;
import com.starter.solana.service.scraperV2.gmgn.pnl.WalletPnlDataFilterCriteria;
import com.starter.solana.service.rabbitmq.message.GmgnScraperTaskMessage;
import com.starter.solana.service.rabbitmq.message.GmgnTelegramTaskMessage;
import com.starter.solana.service.rabbitmq.message.SolTaskMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class MessageProducer {
    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.queue.name.gmgn-telegram:gmgn-telegram-queue}")
    private String gmgnTelegramQueue;

    @Value("${rabbitmq.queue.name.gmgn-scraper:gmgn-scraper-queue}")
    private String gmgnScraperQueue;

    @Value("${rabbitmq.queue.name.sol:sol-queue}")
    private String solQueue;

    @Value("${rabbitmq.queue.name.portfolio:portfolio-queue}")
    private String portfolioQueue;

    public MessageProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void addToQueueGmgnTelegramAnalysis(String walletAddress, List<SmartMoneyAnalysisFilterCriteria> smartMoneyAnalysisFilterCriteriaList) {
        GmgnTelegramTaskMessage task = new GmgnTelegramTaskMessage(
                UUID.randomUUID().toString(),
                walletAddress,
                smartMoneyAnalysisFilterCriteriaList
        );

        rabbitTemplate.convertAndSend(gmgnTelegramQueue, task);
        log.info("GMGN telegram analysis task {} added to queue {}", task.getId(), gmgnTelegramQueue);
    }

    public void addToQueueGmgnScraperAnalysis(String walletAddress, List<WalletPnlDataFilterCriteria> walletPnlDataFilterCriteriaList) {
        GmgnScraperTaskMessage task = new GmgnScraperTaskMessage(
                UUID.randomUUID().toString(),
                walletAddress,
                walletPnlDataFilterCriteriaList
        );

        rabbitTemplate.convertAndSend(gmgnScraperQueue, task);
        log.info("GMGN scraper analysis task {} added to queue {}", task.getId(), gmgnTelegramQueue);
    }

    public void addToQueueSolAnalysis(String walletAddress) {
        SolTaskMessage task = new SolTaskMessage(
                UUID.randomUUID().toString(),
                walletAddress
        );

        rabbitTemplate.convertAndSend(solQueue, task);
        log.info("SWA analysis task {} added to queue {}", task.getId(), solQueue);
    }

    public void addToQueuePortfolioApiAnalysis(String walletAddress, List<PortfolioFilterParams> portfolioFilterParamsList) {
        PortfolioTaskMessage task = new PortfolioTaskMessage(
                UUID.randomUUID().toString(),
                walletAddress,
                portfolioFilterParamsList
        );

        rabbitTemplate.convertAndSend(portfolioQueue, task);
        log.info("Portfolio analysis task {} added to queue {}", task.getId(), portfolioQueue);
    }
}