package com.starter.solana.service.notion.service;

import com.starter.solana.service.notion.NotionConfig;
import com.starter.solana.service.notion.NotionOperations;
import notion.api.v1.model.databases.QueryResults;
import notion.api.v1.model.pages.Page;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class NotionCopyWalletService {

    private static final String WALLET_ADDRESS_PROPERTY = "Wallet address";

    private final NotionOperations notionOps;
    private final NotionConfig config;

    public NotionCopyWalletService(NotionOperations notionOps, NotionConfig config) {
        this.notionOps = notionOps;
        this.config = config;
    }

    public WalletRemovalResult removeInactiveWallets(List<String> activeWalletAddresses) {
        Set<String> activeAddresses = new HashSet<>(activeWalletAddresses);
        List<Page> pages = notionOps.queryAllPagesDatabase(config.getDbotxCopiedWalletsDatabase());

        List<Page> inactiveWallets = pages.stream()
                .filter(page -> !isWalletActive(page, activeAddresses))
                .collect(Collectors.toList());

        inactiveWallets.forEach(page -> notionOps.deletePage(page.getId()));

        return createRemovalResult(inactiveWallets);
    }

    private WalletRemovalResult createRemovalResult(List<Page> removedWallets) {
        List<String> removedAddresses = removedWallets.stream()
                .map(this::extractWalletAddress)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());

        return new WalletRemovalResult(removedAddresses.size(), removedAddresses);
    }

    private Optional<String> extractWalletAddress(Page page) {
        return Optional.of(page.getProperties())
                .map(props -> props.get(WALLET_ADDRESS_PROPERTY))
                .map(prop -> prop.getTitle().getFirst().getPlainText());
    }

    private boolean isWalletActive(Page page, Set<String> activeAddresses) {
        return extractWalletAddress(page)
                .map(activeAddresses::contains)
                .orElse(false);
    }

    public record WalletRemovalResult(int removedCount, List<String> removedAddresses) {
        @Override
        public String toString() {
            return String.format("Removed %d inactive wallets: %s",
                    removedCount,
                    String.join(", ", removedAddresses));
        }
    }
}