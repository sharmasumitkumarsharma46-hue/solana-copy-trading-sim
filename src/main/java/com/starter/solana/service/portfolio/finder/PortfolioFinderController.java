package com.starter.solana.service.portfolio.finder;

import com.starter.solana.service.dbot.task.TaskService;
import com.starter.solana.service.dbot.task.dto.Task;
import com.starter.solana.service.portfolio.PortfolioStats;
import com.starter.solana.service.portfolio.PortfolioStatsRepository;
import com.mongodb.client.result.DeleteResult;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/portfolio")
public class PortfolioFinderController {
    private final PortfolioStatsRepository portfolioStatsRepository;
    private final MongoTemplate mongoTemplate;
    private final TaskService taskService;

    public PortfolioFinderController(PortfolioStatsRepository portfolioStatsRepository, MongoTemplate mongoTemplate, TaskService taskService) {
        this.portfolioStatsRepository = portfolioStatsRepository;
        this.mongoTemplate = mongoTemplate;
        this.taskService = taskService;
    }

    @GetMapping("/stats/{walletAddress}")
    public PortfolioStats getPortfolioByWalletAddress(@PathVariable String walletAddress) {
        return portfolioStatsRepository.findByWalletAddress(walletAddress);
    }

    @DeleteMapping("/stats/{walletAddress}")
    public void deletePortfolioByWalletAddress(@PathVariable String walletAddress) {
        portfolioStatsRepository.deleteById(walletAddress);
    }

    @GetMapping("/stats")
    public List<PortfolioStats> getTradingAnalysisByFilters(@RequestParam(required = false) boolean filterWalletsCopied, @RequestBody PortfolioFilterParams filterParams) {
        Query query = new PortfolioQueryBuilder()
                .withFilterParams(filterParams)
                .build();

        List<PortfolioStats> tradingAnalyses = mongoTemplate.find(query, PortfolioStats.class);

        List<PortfolioStats> collect = tradingAnalyses.stream()
                .filter(portfolioStats -> filterParams.getMinAverageWinToAverageLossRatio() == null || portfolioStats.getAverageWin() / portfolioStats.getAverageLoss() >= filterParams.getMinAverageWinToAverageLossRatio())
                .filter(portfolioStats -> filterParams.getMaxAverageWinToAverageLossRatio() == null || portfolioStats.getAverageWin() / portfolioStats.getAverageLoss() <= filterParams.getMaxAverageWinToAverageLossRatio())
                .filter(portfolioStats -> filterParams.getMinMaxProfitDividedByNetProfit() == null || portfolioStats.getMaxProfit() / portfolioStats.getNetProfit() >= filterParams.getMinMaxProfitDividedByNetProfit())
                .filter(portfolioStats -> filterParams.getMaxMaxProfitDividedByNetProfit() == null || portfolioStats.getMaxProfit() / portfolioStats.getNetProfit() <= filterParams.getMaxMaxProfitDividedByNetProfit())
                .filter(portfolioStats -> filterParams.getMinMaxDrawdownDividedByAverageBuyAmount() == null || portfolioStats.getMaxDrawdown() / portfolioStats.getAverageBuyAmount() >= filterParams.getMinMaxDrawdownDividedByAverageBuyAmount())
                .filter(portfolioStats -> filterParams.getMaxMaxDrawdownDividedByAverageBuyAmount() == null || portfolioStats.getMaxDrawdown() / portfolioStats.getAverageBuyAmount() <= filterParams.getMaxMaxDrawdownDividedByAverageBuyAmount())
                .filter(portfolioStats -> filterParams.getMinFastOrdersToTotalOrders() == null || (double) portfolioStats.getFastOrders() / portfolioStats.getTotalOrders() >= filterParams.getMinFastOrdersToTotalOrders())
                .filter(portfolioStats -> filterParams.getMaxFastOrdersToTotalOrders() == null || (double) portfolioStats.getFastOrders() / portfolioStats.getTotalOrders() <= filterParams.getMaxFastOrdersToTotalOrders())
                .filter(portfolioStats -> filterParams.getMinRoiToMaxProfitDividedByNetProfit() == null || portfolioStats.getRoi() / (portfolioStats.getMaxProfit() / portfolioStats.getNetProfit()) >= filterParams.getMinRoiToMaxProfitDividedByNetProfit())
                .filter(portfolioStats -> filterParams.getMaxRoiToMaxProfitDividedByNetProfit() == null || portfolioStats.getRoi() / (portfolioStats.getMaxProfit() / portfolioStats.getNetProfit()) <= filterParams.getMaxRoiToMaxProfitDividedByNetProfit())
                .collect(Collectors.toList());

        if (filterWalletsCopied)
            return filterAlreadyCopyWallets(collect);

        return collect;
    }


    @NotNull
    private List<PortfolioStats> filterAlreadyCopyWallets(List<PortfolioStats> collect) {
        List<String> alreadyCopiedWallets = taskService.getAllTasks().getRes().stream()
                .flatMap(task -> task.getTargetIds().stream())
                .toList();

        List<String> myWallets = taskService.getAllTasks().getRes().stream()
                .map(Task::getWalletAddress)
                .toList();

        return collect.stream()
                .filter(portfolioStats -> !alreadyCopiedWallets.contains(portfolioStats.getWalletAddress()))
                .filter(portfolioStats -> !myWallets.contains(portfolioStats.getWalletAddress()))
                .toList();
    }

    @DeleteMapping("/stats")
    public String deleteTradingAnalysisByFilters(@RequestBody PortfolioFilterParams filterParams) {
        Query query = new PortfolioQueryBuilder()
                .withFilterParams(filterParams)
                .build();

        DeleteResult remove = mongoTemplate.remove(query, PortfolioStats.class);
        return "Successfully deleted " + remove.getDeletedCount() + " portfolio stats";
    }

}
