package com.starter.solana.service.scraperV2.gmgn.pnl;

import com.starter.solana.service.scraperV2.gmgn.pnl.dto.WalletPnlData;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Slf4j
public class WalletPnlDataFilter {
    public static List<WalletPnlData> filterData(List<WalletPnlData> dataList, WalletPnlDataFilterCriteria criteria) {
        List<Predicate<WalletPnlData>> predicates = new ArrayList<>();

        // Social media filters
        if (criteria.getTwitterBind() != null) {
            predicates.add(data -> data.isTwitterBind() == criteria.getTwitterBind());
        }
        if (criteria.getMinTwitterFansNum() != null) {
            predicates.add(data -> data.getTwitterFansNum() >= criteria.getMinTwitterFansNum());
        }
        if (criteria.getMaxTwitterFansNum() != null) {
            predicates.add(data -> data.getTwitterFansNum() <= criteria.getMaxTwitterFansNum());
        }

        // Balance filters
        if (criteria.getMinEthBalance() != null) {
            predicates.add(data -> Double.parseDouble(data.getEthBalance()) >= criteria.getMinEthBalance());
        }
        if (criteria.getMaxEthBalance() != null) {
            predicates.add(data -> Double.parseDouble(data.getEthBalance()) <= criteria.getMaxEthBalance());
        }
        if (criteria.getMinTotalValue() != null) {
            predicates.add(data -> data.getTotalValue() >= criteria.getMinTotalValue());
        }
        if (criteria.getMaxTotalValue() != null) {
            predicates.add(data -> data.getTotalValue() <= criteria.getMaxTotalValue());
        }

        // Profit and PNL filters
        if (criteria.getMinUnrealizedProfit() != null) {
            predicates.add(data -> data.getUnrealizedProfit() >= criteria.getMinUnrealizedProfit());
        }
        if (criteria.getMaxUnrealizedProfit() != null) {
            predicates.add(data -> data.getUnrealizedProfit() <= criteria.getMaxUnrealizedProfit());
        }
        if (criteria.getMinRealizedProfit() != null) {
            predicates.add(data -> data.getRealizedProfit() >= criteria.getMinRealizedProfit());
        }
        if (criteria.getMaxRealizedProfit() != null) {
            predicates.add(data -> data.getRealizedProfit() <= criteria.getMaxRealizedProfit());
        }
        if (criteria.getMinPnl() != null) {
            predicates.add(data -> data.getPnl() >= criteria.getMinPnl());
        }
        if (criteria.getMaxPnl() != null) {
            predicates.add(data -> data.getPnl() <= criteria.getMaxPnl());
        }
        if (criteria.getMinWinrate() != null) {
            predicates.add(data -> data.getWinrate() >= criteria.getMinWinrate());
        }
        if (criteria.getMaxWinrate() != null) {
            predicates.add(data -> data.getWinrate() <= criteria.getMaxWinrate());
        }

        // Transaction count filters
        if (criteria.getMinBuy30d() != null) {
            predicates.add(data -> data.getBuy30d() >= criteria.getMinBuy30d());
        }
        if (criteria.getMaxBuy30d() != null) {
            predicates.add(data -> data.getBuy30d() <= criteria.getMaxBuy30d());
        }
        if (criteria.getMinSell30d() != null) {
            predicates.add(data -> data.getSell30d() >= criteria.getMinSell30d());
        }
        if (criteria.getMaxSell30d() != null) {
            predicates.add(data -> data.getSell30d() <= criteria.getMaxSell30d());
        }

        // Token metrics
        if (criteria.getMinTokenNum() != null) {
            predicates.add(data -> data.getTokenNum() >= criteria.getMinTokenNum());
        }
        if (criteria.getMaxTokenNum() != null) {
            predicates.add(data -> data.getTokenNum() <= criteria.getMaxTokenNum());
        }
        if (criteria.getMinProfitNum() != null) {
            predicates.add(data -> data.getProfitNum() >= criteria.getMinProfitNum());
        }
        if (criteria.getMaxProfitNum() != null) {
            predicates.add(data -> data.getProfitNum() <= criteria.getMaxProfitNum());
        }

        // Time and activity filters
        if (criteria.getMinLastActiveTimestamp() != null) {
            predicates.add(data -> data.getLastActiveTimestamp() >= criteria.getMinLastActiveTimestamp());
        }
        if (criteria.getMaxLastActiveTimestamp() != null) {
            predicates.add(data -> data.getLastActiveTimestamp() <= criteria.getMaxLastActiveTimestamp());
        }
        if (criteria.getMinAvgHoldingPeriod() != null) {
            predicates.add(data -> data.getAvgHoldingPeriod() >= criteria.getMinAvgHoldingPeriod());
        }
        if (criteria.getMaxAvgHoldingPeriod() != null) {
            predicates.add(data -> data.getAvgHoldingPeriod() <= criteria.getMaxAvgHoldingPeriod());
        }

        // Contract status
        if (criteria.getIsContract() != null) {
            predicates.add(data -> data.isContract() == criteria.getIsContract());
        }

        List<WalletPnlData> filtered = filter(dataList, predicates);

        log.info("Filtered down to {} wallets from initial {} records", filtered.size(), dataList.size());

        return filtered;
    }

    private static List<WalletPnlData> filter(List<WalletPnlData> dataList, List<Predicate<WalletPnlData>> predicates) {
        return dataList.stream()
                .filter(predicates.stream().reduce(x -> true, Predicate::and))
                .toList();
    }
}
