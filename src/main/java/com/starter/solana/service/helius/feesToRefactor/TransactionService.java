package com.starter.solana.service.helius.feesToRefactor;

import com.starter.solana.service.helius.feesToRefactor.dto.AccountData;
import com.starter.solana.service.helius.feesToRefactor.dto.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


//todo cakowity refaktor, albo wyjebanie tego
@Service
public class TransactionService {
    private final List<String> jitoTipAddresses = List.of(
            "96gYZGLnJYVFmbjzopPSU6QiEV5fGqZNyN9nmNhvrZU5",
            "HFqU5x63VTqvQss8hp11i4wVV8bD44PvwucfZ2bU7gRe",
            "Cw8CFyM9FkoMi7K7Crf6HNQqf4uEMzpKw6QNghXLvLkY",
            "ADaUMid9yfUytqMBgopwjb2DTLSokTSzL1zt6iGPaS49",
            "DfXygSm4jCyNCybVYYK6DwvWqjKee8pbDmJGcLWNDXjh",
            "ADuUkR4vqLUMWXxW9gh6D6L8pMSawimctcNZ5pGwDcEt",
            "DttWaMuVvTiduZRnguLF7jNxTgiMBZ1hyAumKUiL2KRL",
            "3AVi9Tg9Uo68tJfuvoKvqKNWKkC5wPdSSdeBnizKZ6jT"
    );

    private final List<String> bloxRouteAddresses = List.of(
            "7ks326H4LbMVaUC8nW5FpC5EoAf5eK5pf4Dsx4HDQLpq",
            "HWEoBxYs7ssKuudEjzjmpfJVX7Dvi7wescFsVx2L5yoY",
            "CZCxCHVB23muAcV276Tad5scJnoTXij1ZGgub6uNo7BT",
            "GtDVvEpGHsWLcJzQzAxQpbCDUqcrfiBER482wRBhRSuH",
            "71hPXkKC7J1P1uAkBB15sn1fvHo37iQTWSunYWVufTdo",
            "9K3Kv3puVNoXjmoAMSCxyT2DKeXZpmNLpfh9D9TLpkJD",
            "BJNj2saY9sWBi6VxYkc3o4bSfRVRJ7dmLkLExDdhTLru",
            "5ArqiUYtUUyK9JBmGuXREzHXpyPDcskzNyFSjA7tbtLf",
            "6U1K9pkFFzGRNr2Nhdq5byJgWQ41BzJ6mZo1gwzLL9dt",
            "5EakciAvnMtpVJPifk9tSfrGbwiLCmg88C4fnhG5hrUw",
            "wcAhphuKnhsvJZprUBFB8fxmp7gHiHu57itXCKGSt7J",
            "FbaDSq19HPhYqD3ESJoi8HwBSHyUKdhDLckdtCXk6Lu9",
            "Byn5wFvNrAXsywL4ANdAirGqZp6vZsR5UABWJELEFhGd",
            "GLtD9Nu91i6VZj3PtZX1DvHA9TtiXeWqgEcfstaYcZYS"
    );

    private final List<String> nextBlockAddresses = List.of(
            "NextbLoCkVtMGcV47JzewQdvBpLqT9TxQFozQkN98pE",
            "NexTbLoCkWykbLuB1NkjXgFWkX9oAtcoagQegygXXA2",
            "NeXTBLoCKs9F1y5PJS9CKrFNNLU1keHW71rfh7KgA1X",
            "NexTBLockJYZ7QD7p2byrUa6df8ndV2WSd8GkbWqfbb",
            "neXtBLock1LeC67jYd1QdAa32kbVeubsfPNTJC1V5At",
            "nEXTBLockYgngeRmRrjDV31mGSekVPqZoMGhQEZtPVG",
            "NEXTbLoCkB51HpLBLojQfpyVAMorm3zzKg7w9NFdqid",
            "nextBLoCkPMgmG8ZgJtABeScP35qLa2AMCNKntAP7Xc"
    );


    private final HeliusServiceOld heliusServiceOld;
    private static final Pattern TRANSACTION_PATTERN = Pattern.compile("(\\w+)\\s+transferred\\s+(\\d+(?:\\.\\d+)?)\\s+(\\w+)\\s+to\\s+(\\w+)");
    private static final Pattern SWAP_PATTERN = Pattern.compile("(\\w+)\\s+swapped\\s+(\\d+(?:\\.\\d+)?)\\s+(\\w+)\\s+for\\s+(\\d+(?:\\.\\d+)?)\\s+(\\w+)");

    public TransactionService(HeliusServiceOld heliusServiceOld) {
        this.heliusServiceOld = heliusServiceOld;
    }

    public List<TransactionDetails> analyzeWallet(String walletAddress){
        List<Transaction> transactions = heliusServiceOld.getTransactions(walletAddress);

        //wait bcs of limit of requests on helius
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        return transactions.stream()
                .map(this::parseTransaction)
                .filter(Objects::nonNull)
                .peek(transactionDetails -> {
                    if (transactionDetails.getJitoFee() == 0) {
                        transactions.stream()
                                .filter(transaction -> transaction.getTimestamp() == transactionDetails.getTimestamp())
                                .filter(transaction -> transaction.getAccountData().stream().anyMatch(accountData -> jitoTipAddresses.contains(accountData.getAccount())))
                                .findFirst()
                                .ifPresent(transaction -> {
                                    long jitoFee = transaction.getAccountData().stream()
                                            .filter(accountData -> jitoTipAddresses.contains(accountData.getAccount()))
                                            .map(AccountData::getNativeBalanceChange)
                                            .findFirst()
                                            .orElse(0L);
                                    transactionDetails.setJitoFee(jitoFee);
                                });
                    }

                    if (transactionDetails.getBloxFee() == 0) {
                        transactions.stream()
                                .filter(transaction -> transaction.getTimestamp() == transactionDetails.getTimestamp())
                                .filter(transaction -> transaction.getAccountData().stream().anyMatch(accountData -> jitoTipAddresses.contains(accountData.getAccount())))
                                .findFirst()
                                .ifPresent(transaction -> {
                                    long bloxFee = transaction.getAccountData().stream()
                                            .filter(accountData -> bloxRouteAddresses.contains(accountData.getAccount()))
                                            .map(AccountData::getNativeBalanceChange)
                                            .findFirst()
                                            .orElse(0L);
                                    transactionDetails.setBloxFee(bloxFee);
                                });
                    }
                })
                .toList();
    }

    public TransactionDetails parseTransaction(Transaction transaction) {
        if (transaction.getDescription().contains("transferred")) {
            return parseTransferTransaction(transaction);
        }
        else if (transaction.getDescription().contains("swapped")) {
            return parseSwapTransaction(transaction);
        }
        return null;
    }

    public TransactionDetails parseTransferTransaction(Transaction transaction) {
        if (transaction.getDescription().contains(" SOL to ")) {
            return null;
        }

        Matcher matcher = TRANSACTION_PATTERN.matcher(transaction.getDescription());
        if (matcher.find()) {
            TransactionDetails details = new TransactionDetails();
            details.setFromAddress(matcher.group(1));
            details.setAmount(Double.parseDouble(matcher.group(2)));
            details.setTokenAddress(matcher.group(3));
            details.setToAddress(matcher.group(4));

            if (isBuyTransaction(transaction.getDescription(), transaction.getFeePayer()))
                details.setType(TransactionDetails.TransactionType.BUY);
            else if (isSellTransaction(transaction.getDescription(), transaction.getFeePayer()))
                details.setType(TransactionDetails.TransactionType.SELL);
            else
                details.setType(TransactionDetails.TransactionType.OTHER);

            long jitoFee = transaction.getAccountData().stream()
                    .filter(accountData -> jitoTipAddresses.contains(accountData.getAccount()))
                    .map(AccountData::getNativeBalanceChange)
                    .findFirst()
                    .orElse(0L);

            details.setJitoFee(jitoFee);

            long bloxFee = transaction.getAccountData().stream()
                    .filter(accountData -> bloxRouteAddresses.contains(accountData.getAccount()))
                    .map(AccountData::getNativeBalanceChange)
                    .findFirst()
                    .orElse(0L);

            details.setBloxFee(bloxFee);

            details.setSignature(transaction.getSignature());
            details.setTimestamp(transaction.getTimestamp());
            details.setFee(transaction.getFee());

            return details;
        }

        return null;
    }

    private TransactionDetails parseSwapTransaction(Transaction transaction) {
        Matcher matcher = SWAP_PATTERN.matcher(transaction.getDescription());
        if (matcher.find()) {
            TransactionDetails details = new TransactionDetails();
            details.setFromAddress(matcher.group(1));

            String fromToken = matcher.group(3);
            String toToken = matcher.group(5);
            double fromAmount = Double.parseDouble(matcher.group(2));
            double toAmount = Double.parseDouble(matcher.group(4));

            if (fromToken.equals("SOL")) {
                details.setType(TransactionDetails.TransactionType.BUY);
                details.setAmount(toAmount);
                details.setTokenAddress(toToken);
            }
            else if (toToken.equals("SOL")) {
                details.setType(TransactionDetails.TransactionType.SELL);
                details.setAmount(fromAmount);
                details.setTokenAddress(fromToken);
            }

            long jitoFee = transaction.getAccountData().stream()
                    .filter(accountData -> jitoTipAddresses.contains(accountData.getAccount()))
                    .map(AccountData::getNativeBalanceChange)
                    .findFirst()
                    .orElse(0L);

            details.setJitoFee(jitoFee);

            long bloxFee = transaction.getAccountData().stream()
                    .filter(accountData -> bloxRouteAddresses.contains(accountData.getAccount()))
                    .map(AccountData::getNativeBalanceChange)
                    .findFirst()
                    .orElse(0L);

            details.setBloxFee(bloxFee);

            details.setSignature(transaction.getSignature());
            details.setTimestamp(transaction.getTimestamp());
            details.setFee(transaction.getFee());

            return details;
        }
        return null;
    }

    public boolean isBuyTransaction(String description, String feePayer) {
        Matcher matcher = TRANSACTION_PATTERN.matcher(description);
        if (matcher.find()) {
            String toAddress = matcher.group(4);
            return toAddress.equals(feePayer);
        }
        return false;
    }

    public boolean isSellTransaction(String description, String feePayer) {
        Matcher matcher = TRANSACTION_PATTERN.matcher(description);
        if (matcher.find()) {
            String fromAddress = matcher.group(1);
            return fromAddress.equals(feePayer);
        }
        return false;
    }

}
