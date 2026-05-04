package com.starter.solana.service.dbot;

import com.starter.solana.service.dbot.task.linked.LinkedTaskService;
import com.starter.solana.service.dbot.task.linked.LinkedTasksRequest;
import com.starter.solana.service.dbot.wallet.WalletService;
import com.starter.solana.service.dbot.wallet.dto.Wallet;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/dbotx")
public class DbotxController {

    private final WalletService walletService;

    private final LinkedTaskService linkedTaskService;

    public DbotxController(@Qualifier("dbotWallet") WalletService walletService,
                           LinkedTaskService linkedTaskService) {
        this.walletService = walletService;
        this.linkedTaskService = linkedTaskService;
    }

    @GetMapping("/get-wallets")
    public List<String> getWallets() {
        return walletService.getAllWallets().getRes()
                .stream()
                .map(Wallet::getAddress)
                .collect(Collectors.toList());
    }

    @PostMapping("/linked-tasks")
    public List<String> createLinkedTasks(@RequestBody LinkedTasksRequest linkedTasksRequest) {
        return linkedTaskService.createLinkedBuyTasks(linkedTasksRequest);
    }
}
