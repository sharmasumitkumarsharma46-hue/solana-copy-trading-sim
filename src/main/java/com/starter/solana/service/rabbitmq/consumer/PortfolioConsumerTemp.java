//package com.starter.solana.service.rabbitmq.consumer;
//
//import com.starter.solana.service.portfolio.PortfolioService;
//import com.starter.solana.service.portfolio.PortfolioStats;
//import com.starter.solana.service.portfolio.PortfolioStatsRepository;
//import com.starter.solana.service.rabbitmq.message.PortfolioTaskMessage;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
//import org.springframework.stereotype.Service;
//
//@Service
//@Slf4j
//public class PortfolioConsumerTemp {
//    private final PortfolioService portfolioService;
//    private final PortfolioStatsRepository portfolioStatsRepository;
//
//    public PortfolioConsumerTemp(PortfolioService portfolioService, PortfolioStatsRepository portfolioStatsRepository) {
//        this.portfolioService = portfolioService;
//        this.portfolioStatsRepository = portfolioStatsRepository;
//    }
//
//    @RabbitListener(queues = "${rabbitmq.queue.name.portfolio}", concurrency = "10")
//    public void processHeliusApiAnalysis(PortfolioTaskMessage task) {
//        try {
//            logTaskStart(task);
//            PortfolioStats portfolioStats = portfolioService.generateStatsWithMinAmountOfOrders(task.getWalletAddress(), 200);
//            portfolioStatsRepository.save(portfolioStats);
//
//            log.info("Task portfolio completed: {}", task.getId());
//        } catch (Exception e) {
//            log.error("Error while analysis portfolio: {}", task.getId(), e);
//        }
//    }
//
//    private void logTaskStart(PortfolioTaskMessage task) {
//        log.info("Thread: {}, Container: {}, Channel: {}",
//                Thread.currentThread().getName(),
//                this.getClass().getName(),
//                task.getId());
//        log.info("Processing task portfolio: {}", task.getId());
//    }
//
//
//}
