package com.starter.solana.service.analyzer.swaps.v3;

import com.starter.solana.service.analyzer.swaps.dto.SwapMetrics;
import org.springframework.stereotype.Service;

import java.text.DecimalFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SwapMetricsFormatter {

    public String formatSwapMetrics(List<SwapMetrics> swapMetrics) {
        Map<Boolean, List<SwapMetrics>> groupedByType = swapMetrics.stream()
                .collect(Collectors.groupingBy(SwapMetrics::isBuy));

        StringBuilder result = new StringBuilder();

        // Buy dbotxTransactions
        result.append("=== BUY TRANSACTIONS ===\n");
        List<SwapMetrics> buyTxs = groupedByType.getOrDefault(true, Collections.emptyList());
        formatTransactions(buyTxs, result);
        result.append(formatSummary(buyTxs));

        // Sell dbotxTransactions
        result.append("\n=== SELL TRANSACTIONS ===\n");
        List<SwapMetrics> sellTxs = groupedByType.getOrDefault(false, Collections.emptyList());
        formatTransactions(sellTxs, result);
        result.append(formatSummary(sellTxs));

        return result.toString();
    }

    private void formatTransactions(List<SwapMetrics> dbotxTransactions, StringBuilder sb) {
        dbotxTransactions.stream()
                .sorted(Comparator.comparing(SwapMetrics::getTimeStamp).reversed())
                .forEach(tx -> sb.append(formatSingleTransaction(tx)));
    }

    private String formatSummary(List<SwapMetrics> dbotxTransactions) {
        if (dbotxTransactions.isEmpty()) {
            return "No dbotxTransactions to summarize\n";
        }

        double avgValue = dbotxTransactions.stream()
                .mapToDouble(SwapMetrics::getSwapDollarValue)
                .average()
                .orElse(0.0);

        double avgPriceImpact = dbotxTransactions.stream()
                .mapToDouble(SwapMetrics::getPriceImpactPercentage)
                .average()
                .orElse(0.0);

        double avgLiquidity = dbotxTransactions.stream()
                .mapToDouble(SwapMetrics::getLiquidityDollarValue)
                .average()
                .orElse(0.0);

        double avgSummaryTip = dbotxTransactions.stream()
                .mapToDouble(tx -> tx.getTxTip() + tx.getTxFee())
                .average()
                .orElse(0.0);

        return String.format("""
            
            === SUMMARY ===
            Average Value: $%s
            Average Price Impact: %.3f%%
            Average Liquidity: $%s
            Average Total Fee: $%.7f
            Number of Transactions: %d
            ----------------------------------------
            
            """,
                formatLargeNumber(avgValue),
                avgPriceImpact,
                formatLargeNumber(avgLiquidity),
                avgSummaryTip,
                dbotxTransactions.size()
        );
    }

    private String formatLargeNumber(double number) {
        DecimalFormat formatter = new DecimalFormat("#,###.##");
        return formatter.format(number);
    }

    private String formatTimestamp(Long timestamp) {
        return LocalDateTime.ofInstant(
                Instant.ofEpochSecond(timestamp),
                ZoneId.systemDefault()
        ).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    private String formatSingleTransaction(SwapMetrics tx) {
        return String.format("""
            Time: %s
            Hash: %s
            Token: %s
            Value: $%s
            Price Impact: %.3f%%
            Tip: $%.6f
            Fee: $%.7f
            Total Fee: $%.7f
            Liquidity: $%s
            Market Cap: $%s
            ----------------------------------------
            """,
                formatTimestamp(tx.getTimeStamp()),
                tx.getTxHash(),
                tx.getTicket(),
                formatLargeNumber(tx.getSwapDollarValue()),
                tx.getPriceImpactPercentage(),
                tx.getTxTip(),
                tx.getTxFee(),
                tx.getSummaryFee(),
                formatLargeNumber(tx.getLiquidityDollarValue()),
                formatLargeNumber(tx.getMarketCapDollarValue())
        );
    }


}
