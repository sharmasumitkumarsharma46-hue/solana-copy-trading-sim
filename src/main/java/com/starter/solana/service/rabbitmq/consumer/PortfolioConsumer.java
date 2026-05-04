package com.starter.solana.service.rabbitmq.consumer;

import com.starter.solana.service.portfolio.PortfolioService;
import com.starter.solana.service.portfolio.PortfolioStats;
import com.starter.solana.service.portfolio.finder.PortfolioDataFilter;
import com.starter.solana.service.portfolio.finder.PortfolioFilterParams;
import com.starter.solana.service.rabbitmq.MessageProducer;
import com.starter.solana.service.rabbitmq.message.PortfolioTaskMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class PortfolioConsumer {
    private final PortfolioService portfolioService;
    private final MessageProducer messageProducer;

    @RabbitListener(queues = "${rabbitmq.queue.name.portfolio}", concurrency = "10")
    public void processPortfolioAnalysis(PortfolioTaskMessage task) {
        try {
            logTaskStart(task);
            PortfolioStats portfolioStats = portfolioService.generateStatsWithMinAmountOfOrders(task.getWalletAddress(), 300);

            boolean matchesAnyCriteria = processFilters(portfolioStats, task.getPortfolioFilterParamsList());
            if (matchesAnyCriteria)
                queueForFurtherProcessing(task.getWalletAddress());

            log.info("Task portfolio completed: {}", task.getId());
        }
        catch (HttpClientErrorException.TooManyRequests e) {
            log.warn("Rate limit exceeded for task: {}. Requeueing wallet {}", task.getId(), task.getWalletAddress());
            messageProducer.addToQueuePortfolioApiAnalysis(task.getWalletAddress(), task.getPortfolioFilterParamsList());
        }
        catch (Exception e) {
            log.error("Error while analysis portfolio: {}", task.getId(), e);
        }
    }

    private void logTaskStart(PortfolioTaskMessage task) {
        log.info("Thread: {}, Container: {}, Channel: {}",
                Thread.currentThread().getName(),
                this.getClass().getName(),
                task.getId());
        log.info("Processing task portfolio: {}", task.getId());
    }

    private boolean processFilters(PortfolioStats stats,
                                   List<PortfolioFilterParams> filterList) {
        if (filterList.isEmpty())
            return true;

        return filterList.stream()
                .anyMatch(criteria -> {
                    List<PortfolioStats> filtered = PortfolioDataFilter.filterData(List.of(stats), criteria);
                    return !filtered.isEmpty();
                });
    }

    private void queueForFurtherProcessing(String walletAddress) {
        messageProducer.addToQueueSolAnalysis(walletAddress);
        log.info("Wallet {} queued for further processing", walletAddress);
    }

}
