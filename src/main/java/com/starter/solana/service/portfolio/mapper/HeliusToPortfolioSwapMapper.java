package com.starter.solana.service.portfolio.mapper;

import com.starter.solana.service.helius.dto.HeliusSwapTransaction;
import com.starter.solana.service.helius.dto.TokenBalanceChange;
import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import com.starter.solana.service.solscan.service.TokenPriceService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class HeliusToPortfolioSwapMapper {

    private final TokenPriceService tokenPriceService;

    @Value("${solscan.token.wsol}")
    private String wsolAddress;

    public HeliusToPortfolioSwapMapper(TokenPriceService tokenPriceService) {
        this.tokenPriceService = tokenPriceService;
    }

    public PortfolioSwapTransaction map(HeliusSwapTransaction heliusSwap) {
        if (heliusSwap.getAccountData() == null || heliusSwap.getAccountData().isEmpty()) {
            return null;
        }

        SwapDetails swapDetails = extractSwapDetails(heliusSwap);
        if (swapDetails == null) {
            return null;
        }

        return buildSwapTransaction(heliusSwap, swapDetails);
    }

    private SwapDetails extractSwapDetails(HeliusSwapTransaction heliusSwap) {
        List<TokenBalanceChange> tokenChanges = extractTokenChanges(heliusSwap);
        Optional<BigDecimal> solChange = extractSolChange(heliusSwap);

        if (isSolTokenSwap(solChange, tokenChanges)) {
            return processSolTokenSwap(solChange.get(), tokenChanges.getFirst());
        } else if (isTokenTokenSwap(tokenChanges)) {
            return processTokenTokenSwap(tokenChanges);
        }

        return null;
    }

    private List<TokenBalanceChange> extractTokenChanges(HeliusSwapTransaction heliusSwap) {
        return heliusSwap.getAccountData().stream()
                .filter(data -> data.getTokenBalanceChanges() != null && !data.getTokenBalanceChanges().isEmpty())
                .flatMap(data -> data.getTokenBalanceChanges().stream())
                .filter(change -> change.getUserAccount().equals(heliusSwap.getFeePayer()))
                .toList();
    }

    private Optional<BigDecimal> extractSolChange(HeliusSwapTransaction heliusSwap) {
        return heliusSwap.getAccountData().stream()
                .filter(data -> data.getAccount().equals(heliusSwap.getFeePayer()))
                .map(data -> new BigDecimal(data.getNativeBalanceChange()).movePointLeft(9))
                .findFirst()
                .map(BigDecimal::abs);
    }

    private boolean isSolTokenSwap(Optional<BigDecimal> solChange, List<TokenBalanceChange> tokenChanges) {
        return solChange.isPresent() && tokenChanges.size() == 1;
    }

    private boolean isTokenTokenSwap(List<TokenBalanceChange> tokenChanges) {
        return tokenChanges.size() >= 2;
    }

    private SwapDetails processSolTokenSwap(BigDecimal solChange, TokenBalanceChange tokenChange) {
        BigDecimal tokenAmount = normalizeTokenAmount(tokenChange);
        boolean isTokenToSol = new BigDecimal(tokenChange.getRawTokenAmount().getTokenAmount()).signum() < 0;

        if (isTokenToSol) {
            return new SwapDetails(
                    PortfolioSwapTransaction.SwapDirection.TOKEN_TO_SOL,
                    tokenChange.getMint(),
                    wsolAddress,
                    tokenAmount,
                    solChange
            );
        } else {
            return new SwapDetails(
                    PortfolioSwapTransaction.SwapDirection.SOL_TO_TOKEN,
                    wsolAddress,
                    tokenChange.getMint(),
                    solChange,
                    tokenAmount
            );
        }
    }

    private SwapDetails processTokenTokenSwap(List<TokenBalanceChange> tokenChanges) {
        Optional<TokenBalanceChange> inputChange = findInputToken(tokenChanges);
        Optional<TokenBalanceChange> outputChange = findOutputToken(tokenChanges);

        if (inputChange.isEmpty() || outputChange.isEmpty()) {
            return null;
        }

        return new SwapDetails(
                PortfolioSwapTransaction.SwapDirection.TOKEN_TO_TOKEN,
                inputChange.get().getMint(),
                outputChange.get().getMint(),
                normalizeTokenAmount(inputChange.get()),
                normalizeTokenAmount(outputChange.get())
        );
    }

    private Optional<TokenBalanceChange> findInputToken(List<TokenBalanceChange> tokenChanges) {
        return tokenChanges.stream()
                .filter(change -> new BigDecimal(change.getRawTokenAmount().getTokenAmount()).signum() < 0)
                .findFirst();
    }

    private Optional<TokenBalanceChange> findOutputToken(List<TokenBalanceChange> tokenChanges) {
        return tokenChanges.stream()
                .filter(change -> new BigDecimal(change.getRawTokenAmount().getTokenAmount()).signum() > 0)
                .findFirst();
    }

    private BigDecimal normalizeTokenAmount(TokenBalanceChange change) {
        return new BigDecimal(change.getRawTokenAmount().getTokenAmount())
                .movePointLeft(change.getRawTokenAmount().getDecimals())
                .abs();
    }

    private PortfolioSwapTransaction buildSwapTransaction(HeliusSwapTransaction heliusSwap, SwapDetails details) {
        BigDecimal dollarValue = calculateDollarValue(heliusSwap.getTimestamp(), details);

        return PortfolioSwapTransaction.builder()
                .transactionId(heliusSwap.getSignature())
                .blockNumber(heliusSwap.getSlot())
                .blockTimestampSec(heliusSwap.getTimestamp())
                .platforms(Collections.singletonList("Helius"))
                .sources(Collections.singletonList(heliusSwap.getSource()))
                .fromTokenAddress(details.fromTokenAddress)
                .toTokenAddress(details.toTokenAddress)
                .fromTokenAmount(details.fromTokenAmount)
                .toTokenAmount(details.toTokenAmount)
                .direction(details.direction)
                .dollarValue(dollarValue.doubleValue())
                .build();
    }

    private BigDecimal calculateDollarValue(long timestamp, SwapDetails details) {
        BigDecimal tokenPrice;

        switch (details.direction) {
            case SOL_TO_TOKEN -> {
                tokenPrice = tokenPriceService.getSolanaPrice(timestamp);
                return tokenPrice.multiply(details.fromTokenAmount);
            }
            case TOKEN_TO_SOL -> {
                tokenPrice = tokenPriceService.getSolanaPrice(timestamp);
                return tokenPrice.multiply(details.toTokenAmount);
            }
            case TOKEN_TO_TOKEN -> {
                tokenPrice = tokenPriceService.getTokenPrice(details.fromTokenAddress, timestamp);
                return tokenPrice.multiply(details.fromTokenAmount);
            }
            default -> {
                return BigDecimal.ZERO;
            }
        }
    }

    private record SwapDetails(
            PortfolioSwapTransaction.SwapDirection direction,
            String fromTokenAddress,
            String toTokenAddress,
            BigDecimal fromTokenAmount,
            BigDecimal toTokenAmount
    ) {}
}