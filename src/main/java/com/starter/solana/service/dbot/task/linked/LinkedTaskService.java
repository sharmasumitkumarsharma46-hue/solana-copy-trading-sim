package com.starter.solana.service.dbot.task.linked;

import com.starter.solana.service.dbot.task.linked.dto.BuySettings;
import com.starter.solana.service.dbot.task.linked.dto.SellSettings;
import com.starter.solana.service.dbot.task.linked.dto.TaskBundle;
import com.starter.solana.service.dbot.wallet.WalletService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class LinkedTaskService {
    private final RestTemplate restTemplate;
    private final WalletService walletService;
    private static final String BASE_URL = "https://api-bot-v1.dbotx.com";

    @Value("${dbotx.apiKey}")
    private String apiKey;

    public LinkedTaskService(RestTemplate restTemplate, WalletService walletService) {
        this.restTemplate = restTemplate;
        this.walletService = walletService;
    }

    public List<String> createLinkedBuyTasks(LinkedTasksRequest linkedTasksRequest) {
        String copyingWalletId = walletService.findWalletIdByAddress(linkedTasksRequest.getCopyingWalletAddress());

        List<TaskBundle> tasks = Arrays.asList(
                createBuyTaskGradeA(linkedTasksRequest.getTaskName(), copyingWalletId, linkedTasksRequest.getCopiedWalletAddress(), linkedTasksRequest.getBuyFee()),
                createBuyTaskGradeB(linkedTasksRequest.getTaskName(), copyingWalletId, linkedTasksRequest.getCopiedWalletAddress(), linkedTasksRequest.getBuyFee()),
                createBuyTaskGradeC(linkedTasksRequest.getTaskName(), copyingWalletId, linkedTasksRequest.getCopiedWalletAddress(), linkedTasksRequest.getBuyFee()),
                createBuyTaskGradeD(linkedTasksRequest.getTaskName(), copyingWalletId, linkedTasksRequest.getCopiedWalletAddress(), linkedTasksRequest.getBuyFee()),
                createSellTaskGradeE(linkedTasksRequest.getTaskName(), copyingWalletId, linkedTasksRequest.getCopiedWalletAddress(), linkedTasksRequest.getSellFee())
        );

        return tasks.stream()
                .map(this::sendTaskRequest)
                .collect(Collectors.toList());
    }

    private String sendTaskRequest(TaskBundle taskBundle) {
        String url = BASE_URL + "/automation/follow_order";
        HttpHeaders headers = createHeaders();
        HttpEntity<TaskBundle> requestEntity = new HttpEntity<>(taskBundle, headers);

        try {
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    String.class
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                log.info("Successfully created task: {}", taskBundle.getName());
                return response.getBody();
            } else {
                String errorMessage = String.format("Failed to create task %s. Status code: %s",
                        taskBundle.getName(), response.getStatusCode());
                log.error(errorMessage);
                throw new TaskCreationException(errorMessage);
            }
        } catch (RestClientException e) {
            String errorMessage = String.format("Error while creating task %s: %s",
                    taskBundle.getName(), e.getMessage());
            log.error(errorMessage, e);
            throw new TaskCreationException(errorMessage, e);
        }
    }

    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-API-KEY", apiKey);
        return headers;
    }

    private TaskBundle createBuyTaskGradeA(String name, String copyingWalletId, List<String> copiedWalletAddresses, double buyFee) {
        return TaskBundle.builder()
                .enabled(Boolean.FALSE)
                .name(name + " A")
                .chain("solana")
                .targetIds(copiedWalletAddresses)
                .walletId(copyingWalletId)
                .groupId(null)
                .buySettings(BuySettings.builder()
                        .enabled(Boolean.TRUE)
                        .buyAmountType("fixed_ratio")
                        .maxBuyAmountUI("1.2")
                        .buyRatio(1.0)
                        .maxBalanceUI(200.0)
                        .reservedAmountUI(0.1)
                        .targetMinAmountUI(0.05)
                        .targetMaxAmountUI(1.2)
                        .minTokenMCUSD(10_000)
                        .maxTokenMCUSD(20_000)
                        .priorityFee(String.valueOf(buyFee))
                        .maxSlippage(0.3)
                        .minLpUsd(5_000)
                        .maxTopHoldPercent(null)
                        .minBurnedLp(null)
                        .buyOncePerWallet(false)
                        .buyExist(false)
                        .concurrentNodes(1)
                        .retries(1)
                        .build())
                .sellSettings(SellSettings.builder()
                        .enabled(Boolean.FALSE)
                        .mode("only_copy")
                        .sellAmountType("follow_ratio")
                        .build())
                .build();
    }

    private TaskBundle createBuyTaskGradeB(String name, String copyingWalletId, List<String> copiedWalletAddresses, double buyFee) {
        return TaskBundle.builder()
                .enabled(Boolean.FALSE)
                .name(name + " B")
                .chain("solana")
                .targetIds(copiedWalletAddresses)
                .walletId(copyingWalletId)
                .groupId(null)
                .buySettings(BuySettings.builder()
                        .enabled(Boolean.TRUE)
                        .buyAmountType("fixed_ratio")
                        .maxBuyAmountUI("2.2")
                        .buyRatio(1.0)
                        .maxBalanceUI(200.0)
                        .reservedAmountUI(0.1)
                        .targetMinAmountUI(0.05)
                        .targetMaxAmountUI(2.2)
                        .minTokenMCUSD(20_000)
                        .maxTokenMCUSD(50_000)
                        .priorityFee(String.valueOf(buyFee))
                        .maxSlippage(0.3)
                        .minLpUsd(8_000)
                        .maxTopHoldPercent(null)
                        .minBurnedLp(null)
                        .buyOncePerWallet(false)
                        .buyExist(false)
                        .concurrentNodes(1)
                        .retries(1)
                        .build())
                .sellSettings(SellSettings.builder()
                        .enabled(Boolean.FALSE)
                        .mode("only_copy")
                        .sellAmountType("follow_ratio")
                        .build())
                .build();
    }

    private TaskBundle createBuyTaskGradeC(String name, String copyingWalletId, List<String> copiedWalletAddresses, double buyFee) {
        return TaskBundle.builder()
                .enabled(Boolean.FALSE)
                .name(name + " C")
                .chain("solana")
                .targetIds(copiedWalletAddresses)
                .walletId(copyingWalletId)
                .groupId(null)
                .buySettings(BuySettings.builder()
                        .enabled(Boolean.TRUE)
                        .buyAmountType("fixed_ratio")
                        .maxBuyAmountUI("3.2")
                        .buyRatio(1.0)
                        .maxBalanceUI(200.0)
                        .reservedAmountUI(0.1)
                        .targetMinAmountUI(0.05)
                        .targetMaxAmountUI(3.2)
                        .minTokenMCUSD(50_000)
                        .maxTokenMCUSD(100_000)
                        .priorityFee(String.valueOf(buyFee))
                        .maxSlippage(0.3)
                        .minLpUsd(20_000)
                        .maxTopHoldPercent(null)
                        .minBurnedLp(null)
                        .buyOncePerWallet(false)
                        .buyExist(false)
                        .concurrentNodes(1)
                        .retries(1)
                        .build())
                .sellSettings(SellSettings.builder()
                        .enabled(Boolean.FALSE)
                        .mode("only_copy")
                        .sellAmountType("follow_ratio")
                        .build())
                .build();
    }

    private TaskBundle createBuyTaskGradeD(String name, String copyingWalletId, List<String> copiedWalletAddresses, double buyFee) {
        return TaskBundle.builder()
                .enabled(Boolean.FALSE)
                .name(name + " D")
                .chain("solana")
                .targetIds(copiedWalletAddresses)
                .walletId(copyingWalletId)
                .groupId(null)
                .buySettings(BuySettings.builder()
                        .enabled(Boolean.TRUE)
                        .buyAmountType("fixed_ratio")
                        .maxBuyAmountUI("4.2")
                        .buyRatio(1.0)
                        .maxBalanceUI(200.0)
                        .reservedAmountUI(0.1)
                        .targetMinAmountUI(0.05)
                        .targetMaxAmountUI(4.2)
                        .minTokenMCUSD(100_000)
                        .maxTokenMCUSD(1_000_000_000)
                        .priorityFee(String.valueOf(buyFee))
                        .maxSlippage(0.3)
                        .minLpUsd(30_000)
                        .maxTopHoldPercent(null)
                        .minBurnedLp(null)
                        .buyExist(false)
                        .concurrentNodes(1)
                        .retries(1)
                        .build())
                .sellSettings(SellSettings.builder()
                        .enabled(Boolean.FALSE)
                        .mode("only_copy")
                        .sellAmountType("follow_ratio")
                        .build())
                .build();
    }

    private TaskBundle createSellTaskGradeE(String name, String copyingWalletId, List<String> copiedWalletAddresses, double sellFee) {
        return TaskBundle.builder()
                .enabled(Boolean.FALSE)
                .name(name + " E")
                .chain("solana")
                .targetIds(copiedWalletAddresses)
                .walletId(copyingWalletId)
                .groupId(null)
                .buySettings(BuySettings.builder()
                        .enabled(Boolean.FALSE)
                        .buyAmountType("fixed_ratio")
                        .maxBuyAmountUI("0.0")
                        .build())
                .sellSettings(SellSettings.builder()
                        .enabled(Boolean.TRUE)
                        .priorityFee(String.valueOf(sellFee))
                        .mode("only_copy")
                        .sellAmountType("follow_ratio")
                        .sellSpeedType("fast")
                        .maxSlippage(0.8)
                        .concurrentNodes(1)
                        .retries(3)
                        .build())
                .build();
    }
}


