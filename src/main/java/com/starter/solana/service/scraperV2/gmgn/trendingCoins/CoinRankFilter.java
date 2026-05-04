package com.starter.solana.service.scraperV2.gmgn.trendingCoins;

import com.starter.solana.service.scraperV2.gmgn.trendingCoins.dto.CoinRank;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

@Slf4j
public class CoinRankFilter {
    public static List<CoinRank> filterData(List<CoinRank> dataList, CoinRankFilterCriteria criteria) {
        if (criteria == null) {
            return dataList;
        }

        List<Predicate<CoinRank>> predicates = new ArrayList<>();

        // Price filters
        addDoubleFilter(predicates, criteria.getMinPrice(), criteria.getMaxPrice(),
                token -> token.getPrice());
                
        addDoubleFilter(predicates, criteria.getMinPriceChangePercent(), criteria.getMaxPriceChangePercent(),
                token -> token.getPriceChangePercent());
                
        addDoubleFilter(predicates, criteria.getMinPriceChangePercent1m(), criteria.getMaxPriceChangePercent1m(),
                token -> token.getPriceChangePercent1m());
                
        addDoubleFilter(predicates, criteria.getMinPriceChangePercent5m(), criteria.getMaxPriceChangePercent5m(),
                token -> token.getPriceChangePercent5m());
                
        addDoubleFilter(predicates, criteria.getMinPriceChangePercent1h(), criteria.getMaxPriceChangePercent1h(),
                token -> token.getPriceChangePercent1h());

        // Volume and liquidity filters
        addIntegerFilter(predicates, criteria.getMinSwaps(), criteria.getMaxSwaps(),
                token -> token.getSwaps());
                
        addDoubleFilter(predicates, criteria.getMinVolume(), criteria.getMaxVolume(),
                token -> token.getVolume());
                
        addDoubleFilter(predicates, criteria.getMinLiquidity(), criteria.getMaxLiquidity(),
                token -> token.getLiquidity());
                
        addDoubleFilter(predicates, criteria.getMinMarketCap(), criteria.getMaxMarketCap(),
                token -> token.getMarketCap());
                
        addDoubleFilter(predicates, criteria.getMinInitialLiquidity(), criteria.getMaxInitialLiquidity(),
                token -> token.getInitialLiquidity());

        // Holder related filters
        addIntegerFilter(predicates, criteria.getMinHolderCount(), criteria.getMaxHolderCount(),
                token -> token.getHolderCount());
                
        addDoubleFilter(predicates, criteria.getMinTop10HolderRate(), criteria.getMaxTop10HolderRate(),
                token -> token.getTop10HolderRate());

        // Transaction filters
        addIntegerFilter(predicates, criteria.getMinBuys(), criteria.getMaxBuys(),
                token -> token.getBuys());
                
        addIntegerFilter(predicates, criteria.getMinSells(), criteria.getMaxSells(),
                token -> token.getSells());

        // Trader metrics
        addDoubleFilter(predicates, criteria.getMinRatTraderAmountRate(), criteria.getMaxRatTraderAmountRate(),
                token -> token.getRatTraderAmountRate());
                
        addDoubleFilter(predicates, criteria.getMinBluechipOwnerPercentage(), criteria.getMaxBluechipOwnerPercentage(),
                token -> token.getBluechipOwnerPercentage());

        // Timestamp filters
        addLongFilter(predicates, criteria.getMinPoolCreationTimestamp(), criteria.getMaxPoolCreationTimestamp(),
                token -> token.getPoolCreationTimestamp());
                
        addLongFilter(predicates, criteria.getMinOpenTimestamp(), criteria.getMaxOpenTimestamp(),
                token -> token.getOpenTimestamp());

        // Level filters
        addIntegerFilter(predicates, criteria.getMinHotLevel(), criteria.getMaxHotLevel(),
                token -> token.getHotLevel());

        // Status filters
        if (criteria.getLaunchpadStatus() != null) {
            predicates.add(token -> criteria.getLaunchpadStatus().equals(token.getLaunchpadStatus()));
        }
        if (criteria.getRenouncedMint() != null) {
            predicates.add(token -> criteria.getRenouncedMint().equals(token.getRenouncedMint()));
        }
        if (criteria.getRenouncedFreezeAccount() != null) {
            predicates.add(token -> criteria.getRenouncedFreezeAccount().equals(token.getRenouncedFreezeAccount()));
        }

        // Boolean filters
        if (criteria.getIsShowAlert() != null) {
            predicates.add(token -> criteria.getIsShowAlert().equals(token.getIsShowAlert()));
        }
        if (criteria.getCreatorClose() != null) {
            predicates.add(token -> criteria.getCreatorClose().equals(token.getCreatorClose()));
        }

        // String match filters
        if (criteria.getChain() != null) {
            predicates.add(token -> criteria.getChain().equals(token.getChain()));
        }
        if (criteria.getBurnStatus() != null) {
            predicates.add(token -> criteria.getBurnStatus().equals(token.getBurnStatus()));
        }
        if (criteria.getCreatorTokenStatus() != null) {
            predicates.add(token -> criteria.getCreatorTokenStatus().equals(token.getCreatorTokenStatus()));
        }

        // Social media presence filters
        if (Boolean.TRUE.equals(criteria.getHasTwitter())) {
            predicates.add(token -> token.getTwitterUsername() != null && !token.getTwitterUsername().isEmpty());
        }
        if (Boolean.TRUE.equals(criteria.getHasWebsite())) {
            predicates.add(token -> token.getWebsite() != null && !token.getWebsite().isEmpty());
        }
        if (Boolean.TRUE.equals(criteria.getHasTelegram())) {
            predicates.add(token -> token.getTelegram() != null && !token.getTelegram().isEmpty());
        }

        return filterWithPredicates(dataList, predicates);
    }

    private static <T> void addDoubleFilter(List<Predicate<CoinRank>> predicates,
                                          Double min, Double max, 
                                          Function<CoinRank, Double> getter) {
        if (min != null) {
            predicates.add(token -> {
                Double value = getter.apply(token);
                return value != null && value >= min;
            });
        }
        if (max != null) {
            predicates.add(token -> {
                Double value = getter.apply(token);
                return value != null && value <= max;
            });
        }
    }

    private static void addIntegerFilter(List<Predicate<CoinRank>> predicates,
                                       Integer min, Integer max, 
                                       Function<CoinRank, Integer> getter) {
        if (min != null) {
            predicates.add(token -> {
                Integer value = getter.apply(token);
                return value != null && value >= min;
            });
        }
        if (max != null) {
            predicates.add(token -> {
                Integer value = getter.apply(token);
                return value != null && value <= max;
            });
        }
    }

    private static void addLongFilter(List<Predicate<CoinRank>> predicates,
                                    Long min, Long max, 
                                    Function<CoinRank, Long> getter) {
        if (min != null) {
            predicates.add(token -> {
                Long value = getter.apply(token);
                return value != null && value >= min;
            });
        }
        if (max != null) {
            predicates.add(token -> {
                Long value = getter.apply(token);
                return value != null && value <= max;
            });
        }
    }

    private static List<CoinRank> filterWithPredicates(List<CoinRank> dataList,
                                                       List<Predicate<CoinRank>> predicates) {
        if (predicates.isEmpty()) {
            return dataList;
        }

        Predicate<CoinRank> compositePredicate = predicates.stream()
                .reduce(x -> true, Predicate::and);

        List<CoinRank> filtered = dataList.stream()
                .filter(compositePredicate)
                .toList();

        log.info("Filtered down to {} tokens from initial {} records", filtered.size(), dataList.size());
        
        return filtered;
    }
}