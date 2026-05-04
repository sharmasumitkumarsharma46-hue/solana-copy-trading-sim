package com.starter.solana.service.stats.dbotx;

import com.starter.solana.service.dbot.records.RecordRequestParams;
import com.starter.solana.service.dbot.records.RecordService;
import com.starter.solana.service.dbot.records.dto.DbotxTransaction;
import com.starter.solana.service.dbot.task.TaskService;
import com.starter.solana.service.dbot.task.dto.Task;
import org.springframework.stereotype.Service;

import java.util.AbstractMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class DbotxStatsService {
    private final TaskService taskService;
    private final RecordService recordService;
    private final DbotxStatsCalculator dbotxStatsCalculator;

    public DbotxStatsService(TaskService taskService, RecordService recordService, DbotxStatsCalculator dbotxStatsCalculator) {
        this.taskService = taskService;
        this.recordService = recordService;
        this.dbotxStatsCalculator = dbotxStatsCalculator;
    }

    public List<DbotxStats> takeStats(long fromTimestamp, long toTimestamp) {
        System.out.println("Getting stats");
        List<Task> allTasks = taskService.getAllTasks().getRes();

        return allTasks.stream()
                .flatMap(task -> getStatsForTaskTargets(task, fromTimestamp, toTimestamp))
                .toList();
    }

    private Stream<DbotxStats> getStatsForTaskTargets(Task task, long fromTimestamp, long toTimestamp) {
        return task.getTargetIds().stream()
                .map(targetId -> {
                    RecordRequestParams build = RecordRequestParams.builder()
                            .chain(task.getChain())
                            .targetWallet(targetId)
                            .configId(task.getId())
                            .build();

                    List<DbotxTransaction> dbotxTransactions = recordService.getAllRecords(build).getRes();
                    List<DbotxTransaction> successDbotxTransactions = filterTransactions(dbotxTransactions, fromTimestamp, toTimestamp, "done");
                    List<DbotxTransaction> failedDbotxTransactions = filterTransactions(dbotxTransactions, fromTimestamp, toTimestamp, "fail");
                    double buyPriorityFee = task.getBuySettings().getPriorityFee();
                    double sellPriorityFee = task.getSellSettings().getPriorityFee();

                    return dbotxStatsCalculator.calculateStats(task.getWalletAddress(), targetId, buyPriorityFee, sellPriorityFee, successDbotxTransactions, failedDbotxTransactions);
                });
    }

    public List<DbotxStats> takeCorrelatedStats(long fromTimestamp, long toTimestamp) {
        System.out.println("Getting stats");
        List<Task> allTasks = taskService.getAllTasks().getRes();

        Map<String, List<Task>> tasksByTarget = allTasks.stream()
                .filter(task -> task.getTargetIds() != null && !task.getTargetIds().isEmpty())
                .flatMap(task -> task.getTargetIds().stream()
                        .map(targetId -> new AbstractMap.SimpleEntry<>(targetId, task)))
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        Collectors.mapping(Map.Entry::getValue, Collectors.toList())
                ));

        return tasksByTarget.entrySet().stream()
                .flatMap(entry -> getStatsForCorrelatedTaskTargets(entry.getKey(), entry.getValue(), fromTimestamp, toTimestamp))
                .toList();
    }

    private Stream<DbotxStats> getStatsForCorrelatedTaskTargets(String targetId, List<Task> tasks, long fromTimestamp, long toTimestamp) {
        List<DbotxTransaction> dbotxTransactions = tasks.stream()
                .flatMap(task -> {
                    RecordRequestParams build = RecordRequestParams.builder()
                            .chain(task.getChain())
                            .targetWallet(targetId)
                            .configId(task.getId())
                            .build();

                    return recordService.getAllRecords(build).getRes().stream();
                })
                .toList();

        List<DbotxTransaction> successDbotxTransactions = filterTransactions(dbotxTransactions, fromTimestamp, toTimestamp, "done");
        List<DbotxTransaction> failedDbotxTransactions = filterTransactions(dbotxTransactions, fromTimestamp, toTimestamp, "fail");

        double buyPriorityFee = tasks.stream()
                .map(task -> task.getBuySettings().getPriorityFee())
                .filter(priorityFee -> priorityFee != 0.0)
                .findFirst()
                .orElse(0.0);

        double sellPriorityFee = tasks.stream()
                .map(task -> task.getSellSettings().getPriorityFee())
                .filter(priorityFee -> priorityFee != 0.0)
                .findFirst()
                .orElse(0.0);

        String myWallet = tasks.stream()
                .map(Task::getWalletAddress)
                .distinct()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No wallet found"));

        return Stream.of(dbotxStatsCalculator.calculateStats(
                myWallet,
                targetId,
                buyPriorityFee,
                sellPriorityFee,
                successDbotxTransactions,
                failedDbotxTransactions
        ));
    }

    private List<DbotxTransaction> filterTransactions(List<DbotxTransaction> allRecords, long fromTimestamp, long toTimestamp, String state) {
        return allRecords.stream()
                .filter(transaction -> transaction.getTimestamp() > fromTimestamp)
                .filter(transaction -> transaction.getTimestamp() < toTimestamp)
                .filter(transaction -> transaction.getState() != null)
                .filter(transaction -> transaction.getState().equalsIgnoreCase(state))
                .toList();
    }
}