package com.starter.solana.service.analyzer.deepdive;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import okhttp3.*;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class DeepDiveService {
    private static final String BASE_URL_CONTAINER1 = "http://localhost:8000";
    private static final String BASE_URL_CONTAINER2 = "http://localhost:7900";
    private static final String ANALYZE_ENDPOINT = "/analyze/";

    private static final OkHttpClient httpClient = new OkHttpClient().newBuilder()
            .connectTimeout(200, TimeUnit.SECONDS)
            .readTimeout(200, TimeUnit.SECONDS)
            .build();

    private final ObjectMapper objectMapper = new ObjectMapper();

    public enum AnalysisContainer {
        MAIN(BASE_URL_CONTAINER1),
        SECOND(BASE_URL_CONTAINER2);

        private final String baseUrl;

        AnalysisContainer(String baseUrl) {
            this.baseUrl = baseUrl;
        }

        public String getBaseUrl() {
            return baseUrl;
        }
    }

    public String completeAnalyze(String walletAddress, String rangeDescription, AnalysisContainer container) {
        StringBuilder formattedResult = new StringBuilder();
        formattedResult.append("=".repeat(80)).append("\n");

        String analyze = analyze(walletAddress, container);
        String analysisResult = formatAnalysis(analyze, rangeDescription);
        formattedResult.append(analysisResult);

        return formattedResult.toString();
    }

    private String analyze(String walletAddress, AnalysisContainer container) {
        try {
            return executeGet(container.getBaseUrl() + ANALYZE_ENDPOINT + walletAddress);
        } catch (Exception e) {
            throw new AnalysisException("Analysis failed for container " + container.name(), e);
        }
    }

    private String formatAnalysis(String rawResponse, String title) {
        try {
            JsonNode root = objectMapper.readTree(rawResponse);
            String result = root.get("result").asText();

            StringBuilder formatted = new StringBuilder();
            formatted.append("\n")
                    .append("=".repeat(80)).append("\n")
                    .append(" ".repeat((80 - title.length()) / 2))
                    .append(title)
                    .append("\n")
                    .append("=".repeat(80))
                    .append("\n\n");

            String[] lines = result.split("\\\\n");
            for (String line : lines) {
                if (!line.trim().isEmpty()) {
                    formatted.append("  ").append(line).append("\n");
                }
            }

            formatted.append("\n");
            return formatted.toString();
        } catch (Exception e) {
            return "Error formatting analysis: " + e.getMessage();
        }
    }

    private String executeGet(String url) throws IOException {
        Request request = new Request.Builder()
                .url(url)
                .get()
                .build();

        return executeRequest(request);
    }

    private String executeRequest(Request request) throws IOException {
        int maxRetries = 3;
        int retryCount = 0;

        while (retryCount < maxRetries) {
            try {
                try (Response response = httpClient.newCall(request).execute()) {
                    if (!response.isSuccessful()) {
                        throw new IOException("Unexpected response code: " + response);
                    }
                    return response.body().string();
                }
            } catch (SocketTimeoutException e) {
                retryCount++;
                if (retryCount == maxRetries) {
                    throw e;
                }
                // Exponential backoff
                try {
                    Thread.sleep(1000 * retryCount);
                } catch (InterruptedException ex) {
                    throw new RuntimeException(ex);
                }
            }
        }
        throw new IOException("Max retries exceeded");
    }
}

class AnalysisException extends RuntimeException {
    public AnalysisException(String message) {
        super(message);
    }

    public AnalysisException(String message, Throwable cause) {
        super(message, cause);
    }
}