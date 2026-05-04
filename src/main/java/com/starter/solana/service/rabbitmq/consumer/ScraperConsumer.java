package com.starter.solana.service.rabbitmq.consumer;

import com.starter.solana.service.analyzer.gmgn.SmartMoneyAnalysisFilterCriteria;
import com.starter.solana.service.rabbitmq.MessageProducer;
import com.starter.solana.service.rabbitmq.message.GmgnScraperTaskMessage;
import com.starter.solana.service.scraperV2.ScrapingFacade;
import com.starter.solana.service.scraperV2.gmgn.pnl.WalletPnlDataFilter;
import com.starter.solana.service.scraperV2.gmgn.pnl.WalletPnlDataFilterCriteria;
import com.starter.solana.service.scraperV2.gmgn.pnl.dto.WalletPnlData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class ScraperConsumer {
    private final ScrapingFacade<WalletPnlData, WalletPnlDataFilterCriteria> walletFacade;
    private final MessageProducer messageProducer;

    public ScraperConsumer(ScrapingFacade<WalletPnlData, WalletPnlDataFilterCriteria> walletFacade,
                           MessageProducer messageProducer) {
        this.walletFacade = walletFacade;
        this.messageProducer = messageProducer;
    }

    @RabbitListener(queues = "${rabbitmq.queue.name.gmgn-scraper}", concurrency = "5")
    public void processGmgnScraperAnalysis(GmgnScraperTaskMessage task) {
        try {
            logTaskStart(task);

            WalletPnlData walletData = fetchWalletData(task.getWalletAddress());
            if (walletData == null) {
                log.info("No wallet data found for address: {}", task.getWalletAddress());
                return;
            }

            if (walletData.getWinrate() == 0.0) {
                log.info("No win rate found for wallet: {} , redirect request to telegram bots", task.getWalletAddress());
                messageProducer.addToQueueGmgnTelegramAnalysis(task.getWalletAddress(), createSmartMoneyFilters());
            }

            boolean matchesAnyCriteria = processFilters(walletData, task.getWalletPnlDataFilterCriteriaList());
            if (matchesAnyCriteria) {
                queueForFurtherProcessing(task.getWalletAddress());
            }

            log.info("Task GMGN completed: {}", task.getId());
        } catch (Exception e) {
            log.error("Error while analysis GMGN: {}", task.getId(), e);
        }
    }

    private void logTaskStart(GmgnScraperTaskMessage task) {
        log.info("Thread: {}, Container: {}, Channel: {}",
                Thread.currentThread().getName(),
                this.getClass().getName(),
                task.getId());
        log.info("Processing task scraper GMGN: {}", task.getId());
    }

    private WalletPnlData fetchWalletData(String walletAddress) {
        String url = "https://gmgn.ai/defi/quotation/v1/smartmoney/sol/walletNew/{walletAddress}?period=7d"
                .replace("{walletAddress}", walletAddress);

        List<WalletPnlData> walletPnlData = walletFacade.scrapeData(url, WalletPnlDataFilterCriteria.builder().build());

        return walletPnlData.stream().findFirst().orElse(null);
    }

    private boolean processFilters(WalletPnlData walletData,
                                   List<WalletPnlDataFilterCriteria> filterCriteriaList) {
        if (filterCriteriaList.isEmpty())
            return true;

        boolean b = filterCriteriaList.stream()
                .anyMatch(criteria -> {
                    List<WalletPnlData> filtered = WalletPnlDataFilter.filterData(List.of(walletData), criteria);
                    return !filtered.isEmpty();
                });

        return b;
    }

    private void queueForFurtherProcessing(String walletAddress) {
        messageProducer.addToQueueSolAnalysis(walletAddress);
        log.info("Wallet {} queued for further processing", walletAddress);
    }

    private List<SmartMoneyAnalysisFilterCriteria> createSmartMoneyFilters() {
        SmartMoneyAnalysisFilterCriteria build = SmartMoneyAnalysisFilterCriteria.builder()
                .minPnl7d(15.0)
                .minWinrate7d(0.2)
                .minRealizedProfit7d(1.0)
                .minTotalProfit(1.0)
                .minBuys7d(10)
                .minSells7d(10)
                .maxAvgBuySum(3.0)
                .minSolBalance(3.0)
                .minUniqueTokens(10)
                .build();

        SmartMoneyAnalysisFilterCriteria build1 = SmartMoneyAnalysisFilterCriteria.builder()
                .minPnl7d(1.0)
                .minWinrate7d(0.2)
                .minRealizedProfit7d(1.0)
                .minTotalProfit(1.0)
                .minBuys7d(200)
                .minSells7d(200)
                .maxAvgBuySum(1.5)
                .minSolBalance(3.0)
                .minUniqueTokens(20)
                .build();

        return List.of(build, build1);
    }


}
