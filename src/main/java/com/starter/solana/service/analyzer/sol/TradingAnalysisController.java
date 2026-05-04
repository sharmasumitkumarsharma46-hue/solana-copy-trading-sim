package com.starter.solana.service.analyzer.sol;

import com.starter.solana.service.dbot.task.TaskService;
import com.starter.solana.service.dbot.task.dto.Task;
import com.mongodb.client.result.DeleteResult;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/trading-analysis")
public class TradingAnalysisController {
    private final TradingAnalysisRepository tradingAnalysisRepository;
    private final TradingAnalysisService tradingAnalysisService;
    private final MongoTemplate mongoTemplate;
    private final TaskService taskService;

    public TradingAnalysisController(TradingAnalysisRepository tradingAnalysisRepository, TradingAnalysisService tradingAnalysisService, MongoTemplate mongoTemplate, TaskService taskService) {
        this.tradingAnalysisRepository = tradingAnalysisRepository;
        this.tradingAnalysisService = tradingAnalysisService;
        this.mongoTemplate = mongoTemplate;
        this.taskService = taskService;
    }

    @PostMapping
    public TradingAnalysis saveTradingAnalysis(@RequestBody TradingAnalysis tradingAnalysis) {
        return tradingAnalysisService.saveTradingAnalysis(tradingAnalysis);
    }

    @GetMapping("/{id}")
    public TradingAnalysis getTradingAnalysisById(@PathVariable String id) {
        return tradingAnalysisRepository.findById(id)
                .orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteTradingAnalysisById(@PathVariable String id) {
        tradingAnalysisRepository.deleteById(id);
    }

    @GetMapping
    public List<TradingAnalysis> getTradingAnalysisByFilters(@RequestParam(required = false) boolean filterWalletsCopied, @RequestBody TradingAnalysisFilterParams filterParams) {
        Query query = new TradingAnalysisQueryBuilder()
                .withFilterParams(filterParams)
                .build();

        List<TradingAnalysis> tradingAnalyses = mongoTemplate.find(query, TradingAnalysis.class);

        //$cond, $multiply i $divide jeeli chcesz przenie zapytanie na poziom mongo
        List<TradingAnalysis> collect = tradingAnalyses.stream()
                .filter(tradingAnalysis -> filterParams.getMinBaseRRTimesWinRate() == null || tradingAnalysis.getAverageBasedRr() * (tradingAnalysis.getWinRate() / 100) >= filterParams.getMinBaseRRTimesWinRate())
                .filter(tradingAnalysis -> filterParams.getMaxBaseRRTimesWinRate() == null || tradingAnalysis.getAverageBasedRr() * (tradingAnalysis.getWinRate() / 100) <= filterParams.getMaxBaseRRTimesWinRate())
                .filter(tradingAnalysis -> filterParams.getMinMedianWinToAverageLossRatio() == null || tradingAnalysis.getMedianWin() / tradingAnalysis.getAverageLoss() >= filterParams.getMinMedianWinToAverageLossRatio())
                .filter(tradingAnalysis -> filterParams.getMaxMedianWinToAverageLossRatio() == null || tradingAnalysis.getMedianWin() / tradingAnalysis.getAverageLoss() <= filterParams.getMaxMedianWinToAverageLossRatio())
                .filter(tradingAnalysis -> filterParams.getMinMaxProfitDividedByNetProfit() == null || tradingAnalysis.getMaxProfit() / tradingAnalysis.getNetProfit() >= filterParams.getMinMaxProfitDividedByNetProfit())
                .filter(tradingAnalysis -> filterParams.getMaxMaxProfitDividedByNetProfit() == null || tradingAnalysis.getMaxProfit() / tradingAnalysis.getNetProfit() <= filterParams.getMaxMaxProfitDividedByNetProfit())
                .filter(tradingAnalysis -> filterParams.getMinMaxDrawdownDividedByAverageBuyAmount() == null || tradingAnalysis.getMaxDrawdown() / tradingAnalysis.getAverageBuyAmount() >= filterParams.getMinMaxDrawdownDividedByAverageBuyAmount())
                .filter(tradingAnalysis -> filterParams.getMaxMaxDrawdownDividedByAverageBuyAmount() == null || tradingAnalysis.getMaxDrawdown() / tradingAnalysis.getAverageBuyAmount() <= filterParams.getMaxMaxDrawdownDividedByAverageBuyAmount())
                .filter(tradingAnalysis -> filterParams.getMinFastOrdersToTotalOrders() == null || (double) tradingAnalysis.getFastOrders() / tradingAnalysis.getTotalOrders() >= filterParams.getMinFastOrdersToTotalOrders())
                .filter(tradingAnalysis -> filterParams.getMaxFastOrdersToTotalOrders() == null || (double) tradingAnalysis.getFastOrders() / tradingAnalysis.getTotalOrders() <= filterParams.getMaxFastOrdersToTotalOrders())
                .filter(tradingAnalysis -> filterParams.getMinRoiToMaxProfitDividedByNetProfit() == null || tradingAnalysis.getRoi() / (tradingAnalysis.getMaxProfit() / tradingAnalysis.getNetProfit()) >= filterParams.getMinRoiToMaxProfitDividedByNetProfit())
                .filter(tradingAnalysis -> filterParams.getMaxRoiToMaxProfitDividedByNetProfit() == null || tradingAnalysis.getRoi() / (tradingAnalysis.getMaxProfit() / tradingAnalysis.getNetProfit()) <= filterParams.getMaxRoiToMaxProfitDividedByNetProfit())
                .filter(tradingAnalysis -> filterParams.getMinPriceImpactRatio() == null || calcPriceImpactRatio(tradingAnalysis) >= filterParams.getMinPriceImpactRatio())
                .filter(tradingAnalysis -> filterParams.getMaxPriceImpactRatio() == null || calcPriceImpactRatio(tradingAnalysis) <= filterParams.getMaxPriceImpactRatio())
                .collect(Collectors.toList());

        if (filterWalletsCopied)
            return filterAlreadyCopyWallets(collect);

        return collect;
    }

    private double calcPriceImpactRatio(TradingAnalysis tradingAnalysis) {
        return tradingAnalysis.getAverageBuyAmount() /
                ((tradingAnalysis.getMcapLessThan5k() * 0.8 +
                        tradingAnalysis.getMcap5kTo20k() * 0.6 +
                        tradingAnalysis.getMcap20kTo50k() * 0.4 +
                        tradingAnalysis.getMcap50kTo100k() * 0.2 +
                        tradingAnalysis.getMcap100kTo300k() * 0.1 +
                        tradingAnalysis.getMcapOver300k() * 0.05
                ) / tradingAnalysis.getTotalOrders());
    }

    @NotNull
    private List<TradingAnalysis> filterAlreadyCopyWallets(List<TradingAnalysis> collect) {
        List<String> alreadyCopiedWallets = taskService.getAllTasks().getRes().stream()
                .flatMap(task -> task.getTargetIds().stream())
                .toList();

        List<String> myWallets = taskService.getAllTasks().getRes().stream()
                .map(Task::getWalletAddress)
                .toList();

        return collect.stream()
                .filter(tradingAnalysis -> !alreadyCopiedWallets.contains(tradingAnalysis.getWalletAddress()))
                .filter(tradingAnalysis -> !myWallets.contains(tradingAnalysis.getWalletAddress()))
                .toList();
    }

    @DeleteMapping
    public String deleteTradingAnalysisByFilters(@RequestBody TradingAnalysisFilterParams filterParams) {
        Query query = new TradingAnalysisQueryBuilder()
                .withFilterParams(filterParams)
                .build();

        DeleteResult remove = mongoTemplate.remove(query, TradingAnalysis.class);
        return "Successfully deleted " + remove.getDeletedCount() + " trading analyses";
    }

}
