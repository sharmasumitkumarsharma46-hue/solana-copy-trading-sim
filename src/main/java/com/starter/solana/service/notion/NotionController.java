package com.starter.solana.service.notion;

import com.starter.solana.service.analyzer.deepdive.DeepDiveService;
import com.starter.solana.service.analyzer.sol.TradingAnalysis;
import com.starter.solana.service.analyzer.swaps.dto.SwapMetrics;
import com.starter.solana.service.analyzer.swaps.v3.SwapMetricsFormatter;
import com.starter.solana.service.analyzer.swaps.v3.SwapMetricsService;
import com.starter.solana.service.dbot.task.TaskService;
import com.starter.solana.service.dbot.task.dto.TaskResponse;
import com.starter.solana.service.helius.feesToRefactor.TransactionDetails;
import com.starter.solana.service.helius.feesToRefactor.TransactionFormatter;
import com.starter.solana.service.helius.feesToRefactor.TransactionService;
import com.starter.solana.service.notion.service.*;
import com.starter.solana.service.stats.dbotx.DbotxStatsService;
import lombok.extern.slf4j.Slf4j;
import notion.api.v1.model.databases.QueryResults;
import notion.api.v1.model.pages.Page;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/notion")
@Slf4j
public class NotionController {
    private final NotionCopyWalletService notionCopyWalletService;
    private final NotionPromisingWalletsService notionPromisingWalletsService;
    private final NotionFirstLookService notionFirstLookService;
    private final NotionTaskService notionTaskService;
    private final DeepDiveService deepDiveService;
    private final TransactionService transactionService;
    private final TransactionFormatter transactionFormatter;
    private final TaskService taskService;
    private final DbotxStatsService dbotxStatsService;
    private final NotionStatsService notionStatsService;
    private final SwapMetricsService swapMetricsService;
    private final SwapMetricsFormatter swapMetricsFormatter;

    public NotionController(NotionCopyWalletService notionCopyWalletService, NotionPromisingWalletsService notionPromisingWalletsService, NotionFirstLookService notionFirstLookService, NotionTaskService notionTaskService, DeepDiveService deepDiveService, TransactionService transactionService, TransactionFormatter transactionFormatter, TaskService taskService, DbotxStatsService dbotxStatsService, NotionStatsService notionStatsService, SwapMetricsService swapMetricsService, SwapMetricsFormatter swapMetricsFormatter) {
        this.notionCopyWalletService = notionCopyWalletService;
        this.notionPromisingWalletsService = notionPromisingWalletsService;
        this.notionFirstLookService = notionFirstLookService;
        this.notionTaskService = notionTaskService;
        this.deepDiveService = deepDiveService;
        this.transactionService = transactionService;
        this.transactionFormatter = transactionFormatter;
        this.taskService = taskService;
        this.dbotxStatsService = dbotxStatsService;
        this.notionStatsService = notionStatsService;
        this.swapMetricsService = swapMetricsService;
        this.swapMetricsFormatter = swapMetricsFormatter;
    }

    @PostMapping("/create-pages/promising-wallets")
    public void createPromisingWalletPages(@RequestBody List<TradingAnalysis> tradingAnalysisList) {
        tradingAnalysisList.forEach(notionPromisingWalletsService::addPromisingWalletsToDatabase);
        log.info("Pages created");
    }

    @PostMapping("/create-pages/dbotx/stats")
    public void createStatPages(@RequestParam("from") long fromTimestamp, @RequestParam("to") long toTimestamp) {
        LocalDateTime now = LocalDateTime.now();
        String format = now.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        dbotxStatsService.takeCorrelatedStats(fromTimestamp, toTimestamp)
                .forEach(stat -> notionStatsService.addStatsToDatabase(format, stat));

        log.info("Pages created");
    }

    @PostMapping("/update-pages/tasks")
    public void updateTasksFromDbotx() {
        TaskResponse allTasks = taskService.getAllTasks();
        notionTaskService.updateAllTasks(allTasks.getRes());
    }

    @PostMapping("/update-pages/first-look/extended-metrics")
    public void updateAllExtendedMetricsInFirstLookPages(@RequestParam String rangeDescription,
                                                         @RequestParam boolean replace,
                                                         @RequestParam DeepDiveService.AnalysisContainer container) {
        List<Page> pages = notionFirstLookService.findDatabase();
        pages.forEach(page -> {
            String walletAddress = page.getProperties().get("Copy wallet").getTitle().getFirst().getPlainText();
            String extendedMetrics = deepDiveService.completeAnalyze(walletAddress, rangeDescription, container);
            notionFirstLookService.updateColumn(page, "Extended metrics", extendedMetrics, replace);
        });

        log.info("Pages extended metrics updated");
    }

    @PostMapping("/update-pages/first-look/fees-metrics/helius")
    public void updateAllFeesMetricsInFirstLookPagesByHelius() {
        List<Page> pages = notionFirstLookService.findDatabase();
        pages.forEach(page -> {
            String walletAddress = page.getProperties().get("Copy wallet").getTitle().getFirst().getPlainText();
            List<TransactionDetails> feesMetrics = transactionService.analyzeWallet(walletAddress);
            String formattedTransactionsFees = transactionFormatter.formatTransactionsFees(feesMetrics);
            notionFirstLookService.updateColumn(page, "Fees metrics", formattedTransactionsFees);
        });

        log.info("Pages fees metrics updated");
    }

    @PostMapping("/update-pages/first-look/fees-metrics/solscan")
    public void updateAllFeesMetricsInFirstLookPagesBySolscan(@RequestParam int limit) {
        List<Page> pages = notionFirstLookService.findDatabase();
        pages.forEach(page -> {
            String walletAddress = page.getProperties().get("Copy wallet").getTitle().getFirst().getPlainText();
            List<SwapMetrics> txsDetails = swapMetricsService.getTxsDetailsWithoutLiquidityPool(walletAddress, limit);
            String formattedSwapMetrics = swapMetricsFormatter.formatSwapMetrics(txsDetails);
            notionFirstLookService.updateColumn(page, "Fees metrics", formattedSwapMetrics);
        });

        log.info("Pages fees metrics updated");
    }

    @PostMapping("/update-pages/first-look/swap-metrics")
    public void updateAllFeesMetricsInFirstLookPagesV2(@RequestParam int limit) {
        List<Page> pages = notionFirstLookService.findDatabase();
        pages.forEach(page -> {
            String walletAddress = page.getProperties().get("Copy wallet").getTitle().getFirst().getPlainText();
            List<SwapMetrics> txsDetails = swapMetricsService.getTxsDetails(walletAddress, limit);
            String formattedSwapMetrics = swapMetricsFormatter.formatSwapMetrics(txsDetails);
            notionFirstLookService.updateColumn(page, "Fees metrics", formattedSwapMetrics);
        });

        log.info("Pages fees metrics updated");
    }

    @DeleteMapping("/delete-pages/copy-wallets")
    public NotionCopyWalletService.WalletRemovalResult deleteInactiveCopyWalletsPages() {
        List<String> copyWalletsInDbotx = taskService.getAllTasks().getRes().stream()
                .flatMap(task -> task.getTargetIds().stream())
                .toList();

        return notionCopyWalletService.removeInactiveWallets(copyWalletsInDbotx);
    }

}

