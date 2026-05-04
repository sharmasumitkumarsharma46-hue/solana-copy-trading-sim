package com.starter.solana.service.dbot.wallet;

import com.starter.solana.service.dbot.wallet.dto.WalletResponse;
import com.starter.solana.service.dbot.wallet.dto.Wallet;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service("dbotWallet")
public class WalletService {

    private final RestTemplate restTemplate;
    private static final String BASE_URL = "https://api-bot-v1.dbotx.com/account/wallets";

    @Value("${dbotx.apiKey}")
    private String API_KEY;

    public WalletService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String findWalletIdByAddress(String walletAddress) {
        WalletResponse allWallets = getAllWallets();
        Wallet wallet = allWallets.getRes().stream()
                .filter(res -> res.getAddress().equals(walletAddress))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Wallet %s not found in dbot".formatted(walletAddress)));

        return wallet.getId();
    }

    public WalletResponse getAllWallets() {
        List<Wallet> allWallets = new ArrayList<>();
        int currentPage = 0;
        WalletResponse lastWalletResponse;

        do {
            String url = String.format("%s?type=solana&page=%d", BASE_URL, currentPage);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("X-API-KEY", API_KEY);

            HttpEntity<?> requestEntity = new HttpEntity<>(headers);

            ResponseEntity<WalletResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    requestEntity,
                    WalletResponse.class
            );

            if (response.getStatusCode() != HttpStatus.OK) {
                throw new RuntimeException("Failed to fetch wallets. Status code: " + response.getStatusCode());
            }

            lastWalletResponse = response.getBody();
            if (lastWalletResponse != null && lastWalletResponse.getRes() != null && !lastWalletResponse.getRes().isEmpty()) {
                allWallets.addAll(lastWalletResponse.getRes());
                currentPage++;
            }

        } while (lastWalletResponse != null && lastWalletResponse.getRes() != null && !lastWalletResponse.getRes().isEmpty());

        WalletResponse finalWalletResponse = new WalletResponse();
        finalWalletResponse.setErr(false);
        finalWalletResponse.setRes(allWallets);
        finalWalletResponse.setDocs(lastWalletResponse != null ? lastWalletResponse.getDocs() : null);

        return finalWalletResponse;
    }
}