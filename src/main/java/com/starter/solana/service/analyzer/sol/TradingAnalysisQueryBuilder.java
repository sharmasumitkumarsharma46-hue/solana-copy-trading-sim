package com.starter.solana.service.analyzer.sol;

import com.mongodb.BasicDBObject;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.Date;

/**
 * Builder do tworzenia dynamicznych zapyta dla kolekcji TradingAnalysis.
 */
public class TradingAnalysisQueryBuilder {

    private final Query query;

    public TradingAnalysisQueryBuilder() {
        this.query = new Query();
    }

    /**
     * Dodaje kryteria z obiektu TradingAnalysisFilterParams.
     *
     * @param params Obiekt zawierajcy wszystkie moliwe parametry filtrowania.
     * @return Instancja TradingAnalysisQueryBuilder z dodanymi kryteriami.
     */
    public TradingAnalysisQueryBuilder withFilterParams(TradingAnalysisFilterParams params) {
        if (params == null) {
            return this;
        }

        if (params == null) {
            return this;
        }

        // Filtrowanie po dacie utworzenia
        addDateTimeCriteria(params.getMinCreatedDateTime(), params.getMaxCreatedDateTime());

        // Filtrowanie po walletAddress
        if (params.getWalletAddress() != null && !params.getWalletAddress().isEmpty())
            query.addCriteria(Criteria.where("walletAddress").is(params.getWalletAddress()));

        // Overall Statistics
        addNumericCriteria("totalOrders", params.getMinTotalOrders(), params.getMaxTotalOrders());
        addNumericCriteria("totalTrades", params.getMinTotalTrades(), params.getMaxTotalTrades());
        addNumericCriteria("winningTrades", params.getMinWinningTrades(), params.getMaxWinningTrades());
        addNumericCriteria("losingTrades", params.getMinLosingTrades(), params.getMaxLosingTrades());
        addNumericCriteria("unpurchasedPairs", params.getMinUnpurchasedPairs(), params.getMaxUnpurchasedPairs());
        addNumericCriteria("snipedTrades", params.getMinSnipedTrades(), params.getMaxSnipedTrades());
        addNumericCriteria("overSold", params.getMinOverSold(), params.getMaxOverSold());

        // Financial Metrics
        addNumericCriteria("totalVolume", params.getMinTotalVolume(), params.getMaxTotalVolume());
        addNumericCriteria("netProfit", params.getMinNetProfit(), params.getMaxNetProfit());
        addNumericCriteria("roi", params.getMinRoi(), params.getMaxRoi());
        addNumericCriteria("percentRoi", params.getMinPercentRoi(), params.getMaxPercentRoi());
        addNumericCriteria("fixedRoi", params.getMinFixedRoi(), params.getMaxFixedRoi());
        addNumericCriteria("averageBuyAmount", params.getMinAverageBuyAmount(), params.getMaxAverageBuyAmount());
        addNumericCriteria("averageGasFee", params.getMinAverageGasFee(), params.getMaxAverageGasFee());
        addNumericCriteria("averageJitoTip", params.getMinAverageJitoTip(), params.getMaxAverageJitoTip());
        addNumericCriteria("averageBloxTip", params.getMinAverageBloxTip(), params.getMaxAverageBloxTip());

        // Performance Metrics
        addNumericCriteria("winRate", params.getMinWinRate(), params.getMaxWinRate());
        addNumericCriteria("averageBasedRr", params.getMinAverageBasedRr(), params.getMaxAverageBasedRr());
        addNumericCriteria("averageRFactorRr", params.getMinAverageRFactorRr(), params.getMaxAverageRFactorRr());
        addNumericCriteria("medianWin", params.getMinMedianWin(), params.getMaxMedianWin());
        addNumericCriteria("averageLoss", params.getMinAverageLoss(), params.getMaxAverageLoss());
        addNumericCriteria("longestWinningStreak", params.getMinLongestWinningStreak(), params.getMaxLongestWinningStreak());
        addNumericCriteria("longestLosingStreak", params.getMinLongestLosingStreak(), params.getMaxLongestLosingStreak());
        addNumericCriteria("maxDrawdown", params.getMinMaxDrawdown(), params.getMaxMaxDrawdown());
        addNumericCriteria("maxProfit", params.getMinMaxProfit(), params.getMaxMaxProfit());
        addNumericCriteria("avgPurchasesBeforeSales", params.getMinAvgPurchasesBeforeSales(), params.getMaxAvgPurchasesBeforeSales());
        addNumericCriteria("maxPurchasesBeforeSales", params.getMinMaxPurchasesBeforeSales(), params.getMaxMaxPurchasesBeforeSales());

        // Time Characteristics
        addNumericCriteria("fastOrders", params.getMinFastOrders(), params.getMaxFastOrders());
        addNumericCriteria("averageOrdersPerDay", params.getMinAverageOrdersPerDay(), params.getMaxAverageOrdersPerDay());
        addNumericCriteria("uniqueTradingDays", params.getMinUniqueTradingDays(), params.getMaxUniqueTradingDays());
        addNumericCriteria("averageWinningDuration", params.getMinAverageWinningDuration(), params.getMaxAverageWinningDuration());
        addNumericCriteria("averageLosingDuration", params.getMinAverageLosingDuration(), params.getMaxAverageLosingDuration());

        // Pumpfun Metrics
        addNumericCriteria("totalPfTokens", params.getMinTotalPfTokens(), params.getMaxTotalPfTokens());
        addNumericCriteria("totalPfTokensPercentage", params.getMinTotalPfTokensPercentage(), params.getMaxTotalPfTokensPercentage());
        addNumericCriteria("migratedTokens", params.getMinMigratedTokens(), params.getMaxMigratedTokens());
        addNumericCriteria("migratedTokensPercentage", params.getMinMigratedTokensPercentage(), params.getMaxMigratedTokensPercentage());

        // MCAP Characteristics
        addNumericCriteria("mcapLessThan5k", params.getMinMcapLessThan5k(), params.getMaxMcapLessThan5k());
        addNumericCriteria("mcap5kTo20k", params.getMinMcap5kTo20k(), params.getMaxMcap5kTo20k());
        addNumericCriteria("mcap20kTo50k", params.getMinMcap20kTo50k(), params.getMaxMcap20kTo50k());
        addNumericCriteria("mcap50kTo100k", params.getMinMcap50kTo100k(), params.getMaxMcap50kTo100k());
        addNumericCriteria("mcap100kTo300k", params.getMinMcap100kTo300k(), params.getMaxMcap100kTo300k());
        addNumericCriteria("mcapOver300k", params.getMinMcapOver300k(), params.getMaxMcapOver300k());

        // Liquidity Characteristics
        addNumericCriteria("liquidityLessThan5k", params.getMinLiquidityLessThan5k(), params.getMaxLiquidityLessThan5k());
        addNumericCriteria("liquidity5kTo20k", params.getMinLiquidity5kTo20k(), params.getMaxLiquidity5kTo20k());
        addNumericCriteria("liquidity20kTo50k", params.getMinMcap20kTo50k(), params.getMaxMcap20kTo50k());
        addNumericCriteria("liquidity50kTo100k", params.getMinLiquidity50kTo100k(), params.getMaxLiquidity50kTo100k());
        addNumericCriteria("liquidity100kTo300k", params.getMinLiquidity100kTo300k(), params.getMaxLiquidity100kTo300k());
        addNumericCriteria("liquidityOver300k", params.getMinLiquidityOver300k(), params.getMaxLiquidityOver300k());

        // Filtered Orders
        addNumericCriteria("filteredOrders", params.getMinFilteredOrders(), params.getMaxFilteredOrders());

        return this;
    }

    /**
     * Dodaje kryteria dla danego pola numerycznego do zapytania.
     *
     * @param fieldName Nazwa pola w dokumencie MongoDB.
     * @param min       Minimalna warto (moe by null).
     * @param max       Maksymalna warto (moe by null).
     * @param <T>       Typ numeryczny (Integer, Double, Long).
     */
    private <T extends Comparable<T>> void addNumericCriteria(String fieldName, T min, T max) {
        if (min != null && max != null) {
            query.addCriteria(Criteria.where(fieldName).gte(min).lte(max));
        } else if (min != null) {
            query.addCriteria(Criteria.where(fieldName).gte(min));
        } else if (max != null) {
            query.addCriteria(Criteria.where(fieldName).lte(max));
        }
    }

    private void addDateTimeCriteria(LocalDateTime minDateTime, LocalDateTime maxDateTime) {
        if (minDateTime != null && maxDateTime != null) {
            query.addCriteria(Criteria.where("_id").gte(
                    new ObjectId(Date.from(minDateTime.atZone(ZoneId.systemDefault()).toInstant()))
            ).lte(
                    new ObjectId(Date.from(maxDateTime.atZone(ZoneId.systemDefault()).toInstant()))
            ));
        } else if (minDateTime != null) {
            query.addCriteria(Criteria.where("_id").gte(
                    new ObjectId(Date.from(minDateTime.atZone(ZoneId.systemDefault()).toInstant()))
            ));
        } else if (maxDateTime != null) {
            query.addCriteria(Criteria.where("_id").lte(
                    new ObjectId(Date.from(maxDateTime.atZone(ZoneId.systemDefault()).toInstant()))
            ));
        }
    }


    private void addNumericCriteriaWithExpr(Criteria exprCriteria, Double min, Double max) {
        if (min != null && max != null) {
            query.addCriteria(exprCriteria.gte(min).lte(max));
        } else if (min != null) {
            query.addCriteria(exprCriteria.gte(min));
        } else if (max != null) {
            query.addCriteria(exprCriteria.lte(max));
        }
    }




    /**
     * Buduje obiekt Query z dodanymi kryteriami.
     *
     * @return Obiekt Query.
     */
    public Query build() {
        return query;
    }
}