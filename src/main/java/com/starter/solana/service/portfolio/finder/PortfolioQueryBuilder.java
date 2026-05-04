package com.starter.solana.service.portfolio.finder;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

public class PortfolioQueryBuilder {
    private final Query query;

    public PortfolioQueryBuilder() {
        this.query = new Query();
    }

    public PortfolioQueryBuilder withFilterParams(PortfolioFilterParams params) {
        if (params == null) {
            return this;
        }

        // Filtrowanie po dacie utworzenia
        addDateTimeCriteria(params.getMinCreatedDateTime(), params.getMaxCreatedDateTime());

        // Filtrowanie po walletAddress
        if (params.getWalletAddress() != null && !params.getWalletAddress().isEmpty()) {
            query.addCriteria(Criteria.where("walletAddress").is(params.getWalletAddress()));
        }

        // Overall Statistics
        addNumericCriteria("totalOrders", params.getMinTotalOrders(), params.getMaxTotalOrders());
        addNumericCriteria("filteredOrders", params.getMinFilteredOrders(), params.getMaxFilteredOrders());
        addNumericCriteria("totalTrades", params.getMinTotalTrades(), params.getMaxTotalTrades());
        addNumericCriteria("winTrades", params.getMinWinTrades(), params.getMaxWinTrades());
        addNumericCriteria("lossTrades", params.getMinLossTrades(), params.getMaxLossTrades());

        // Financial Metrics
        addNumericCriteria("netProfit", params.getMinNetProfit(), params.getMaxNetProfit());
        addNumericCriteria("roi", params.getMinRoi(), params.getMaxRoi());
        addNumericCriteria("fixedRoi", params.getMinFixedRoi(), params.getMaxFixedRoi());
        addNumericCriteria("averageBuyAmount", params.getMinAverageBuyAmount(), params.getMaxAverageBuyAmount());

        // Performance Metrics
        addNumericCriteria("longestPositiveStreak", params.getMinLongestPositiveStreak(), params.getMaxLongestPositiveStreak());
        addNumericCriteria("longestNegativeStreak", params.getMinLongestNegativeStreak(), params.getMaxLongestNegativeStreak());
        addNumericCriteria("maxProfit", params.getMinMaxProfit(), params.getMaxMaxProfit());
        addNumericCriteria("maxDrawdown", params.getMinMaxDrawdown(), params.getMaxMaxDrawdown());
        addNumericCriteria("averageWin", params.getMinAverageWin(), params.getMaxAverageWin());
        addNumericCriteria("averageLoss", params.getMinAverageLoss(), params.getMaxAverageLoss());
        addNumericCriteria("medianWin", params.getMinMedianWin(), params.getMaxMedianWin());
        addNumericCriteria("medianLoss", params.getMinMedianLoss(), params.getMaxMedianLoss());
        addNumericCriteria("winRate", params.getMinWinRate(), params.getMaxWinRate());

        // Time Characteristics
        addNumericCriteria("uniqueTradingDays", params.getMinUniqueTradingDays(), params.getMaxUniqueTradingDays());
        addNumericCriteria("averageOrdersPerDay", params.getMinAverageOrdersPerDay(), params.getMaxAverageOrdersPerDay());
        addNumericCriteria("fastOrders", params.getMinFastOrders(), params.getMaxFastOrders());

        // Trading Behavior
        addNumericCriteria("averagePurchasesBeforeSale", params.getMinAveragePurchasesBeforeSale(), params.getMaxAveragePurchasesBeforeSale());
        addNumericCriteria("maxPurchasesBeforeSale", params.getMinMaxPurchasesBeforeSale(), params.getMaxMaxPurchasesBeforeSale());

        return this;
    }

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

    public Query build() {
        return query;
    }
}
