package com.starter.solana.service.helius.feesToRefactor;

import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionFormatter {

    private static final double LAMPORTS_PER_SOL = 1_000_000_000.0;

    public String formatTransactionsFees(List<TransactionDetails> transactionDetails) {
        StringBuilder formattedResult = new StringBuilder();

        List<TransactionDetails> buyTransactions = transactionDetails.stream()
                .filter(t -> t.getType() == TransactionDetails.TransactionType.BUY)
                .sorted(Comparator.comparing(TransactionDetails::getTimestamp).reversed())
                .collect(Collectors.toList());

        List<TransactionDetails> sellTransactions = transactionDetails.stream()
                .filter(t -> t.getType() == TransactionDetails.TransactionType.SELL)
                .sorted(Comparator.comparing(TransactionDetails::getTimestamp).reversed())
                .collect(Collectors.toList());

        // Formatowanie transakcji kupna
        formattedResult.append("=== BUY TRANSACTIONS ===\n");
        formattedResult.append("-".repeat(80)).append("\n");
        buyTransactions.forEach(t -> formattedResult.append(formatTransaction(t)).append("\n"));
        formattedResult.append("\nTotal Buy Fees: ").append(formatTotalFees(buyTransactions)).append("\n");

        // Formatowanie transakcji sprzeday
        formattedResult.append("\n=== SELL TRANSACTIONS ===\n");
        formattedResult.append("-".repeat(80)).append("\n");
        sellTransactions.forEach(t -> formattedResult.append(formatTransaction(t)).append("\n"));
        formattedResult.append("\nTotal Sell Fees: ").append(formatTotalFees(sellTransactions)).append("\n");

        // Cakowite opaty
        formattedResult.append("\n=== TOTAL FEES ===\n");
        formattedResult.append(formatTotalFees(transactionDetails));

        return formattedResult.toString();
    }

    private String formatTransaction(TransactionDetails transactionDetail) {
        double totalFees = convertLamportsToSol(
                transactionDetail.getFee() +
                        transactionDetail.getJitoFee() +
                        transactionDetail.getBloxFee()
        );

        return String.format("Signature: %s\nFees: %.5f SOL (TX) | %.5f SOL (Jito) | %.5f SOL (Blox) | %.5f SOL (Total)\n",
                transactionDetail.getSignature(),
                convertLamportsToSol(transactionDetail.getFee()),
                convertLamportsToSol(transactionDetail.getJitoFee()),
                convertLamportsToSol(transactionDetail.getBloxFee()),
                totalFees
        );
    }

    private String formatTotalFees(List<TransactionDetails> transactions) {
        long totalTxFees = transactions.stream().mapToLong(TransactionDetails::getFee).sum();
        long totalJitoFees = transactions.stream().mapToLong(TransactionDetails::getJitoFee).sum();
        long totalBloxFees = transactions.stream().mapToLong(TransactionDetails::getBloxFee).sum();
        double totalAllFees = convertLamportsToSol(totalTxFees + totalJitoFees + totalBloxFees);

        return String.format("%.5f SOL (TX) | %.5f SOL (Jito) | %.5f SOL (Blox) | %.5f SOL (Total)",
                convertLamportsToSol(totalTxFees),
                convertLamportsToSol(totalJitoFees),
                convertLamportsToSol(totalBloxFees),
                totalAllFees
        );
    }

    private double convertLamportsToSol(long lamports) {
        return lamports / LAMPORTS_PER_SOL;
    }
}