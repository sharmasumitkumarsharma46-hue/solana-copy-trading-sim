package com.starter.solana.service.solscan.util;

import com.starter.solana.service.solscan.response.WalletTokenAccountsResponse;

import java.math.BigInteger;
import java.util.List;

public class WalletHoldingFormatter {
    public static String formatWalletHoldings(List<String> walletAddresses,
                                              List<List<WalletTokenAccountsResponse.TokenData>> walletHoldingTokens) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < walletHoldingTokens.size(); i++) {
            String walletAddress = walletAddresses.get(i);
            List<WalletTokenAccountsResponse.TokenData> tokens = walletHoldingTokens.get(i);

            result.append("=".repeat(50)).append("\n");
            result.append("https://gmgn.ai/sol/address/").append(walletAddress).append("\n");
            result.append("-".repeat(50)).append("\n");

            if (tokens.isEmpty()) {
                result.append("No tokens found\n");
            } else {
                formatTokenDetails(tokens, result);
            }

            result.append("\n");
        }

        return result.toString();
    }

    private static void formatTokenDetails(List<WalletTokenAccountsResponse.TokenData> tokens, StringBuilder builder) {
        tokens.forEach(token -> {
            BigInteger normalizedAmount = calculateNormalizedAmount(token);
            builder.append(String.format("Token Address: %-44s", token.getToken_address()))
                    .append(String.format(" Amount: %,d", normalizedAmount))
                    .append("\n");
        });
    }

    private static BigInteger calculateNormalizedAmount(WalletTokenAccountsResponse.TokenData token) {
        return token.getAmount().divide(BigInteger.TEN.pow(token.getToken_decimals()));
    }

}
