package com.starter.solana.service.selenium;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class ProxyManager {
    private static final List<String> proxyList = new ArrayList<>();;
    private static final Random random = new Random();

    public static String takeRandomProxy() {
        if (proxyList.isEmpty()) {
            getProxyList();
        }

        if (!proxyList.isEmpty()) {
            int randomIndex = random.nextInt(proxyList.size());
            String randomProxy = proxyList.get(randomIndex);
            proxyList.remove(randomIndex);
            return randomProxy;
        }

        return null;
    }

    private static List<String> getProxyList() {
        try {
            HttpClient httpClient = HttpClient.newHttpClient();
            String proxyUrl = "https://raw.githubusercontent.com/proxifly/free-proxy-list/main/proxies/protocols/https/data.txt";
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(proxyUrl))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            String responseBody = response.body();

            String[] lines = responseBody.split("\\r?\\n");
            proxyList.addAll(Arrays.asList(lines));
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

        return proxyList;
    }

}