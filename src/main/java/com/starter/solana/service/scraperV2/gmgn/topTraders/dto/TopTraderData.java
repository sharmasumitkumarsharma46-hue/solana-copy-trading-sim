package com.starter.solana.service.scraperV2.gmgn.topTraders.dto;

import com.starter.solana.service.scraperV2.gmgn.topTraders.dto.NativeTransfer;
import com.starter.solana.service.scraperV2.strategy.ScrapedData;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class TopTraderData implements ScrapedData {
    private String address;

    @JsonProperty("addr_type")
    private int addrType;

    @JsonProperty("amount_cur")
    private double amountCur;

    @JsonProperty("usd_value")
    private double usdValue;

    @JsonProperty("cost_cur")
    private double costCur;

    @JsonProperty("sell_amount_cur")
    private double sellAmountCur;

    @JsonProperty("sell_amount_percentage")
    private double sellAmountPercentage;

    @JsonProperty("sell_volume_cur")
    private double sellVolumeCur;

    @JsonProperty("buy_volume_cur")
    private double buyVolumeCur;

    @JsonProperty("buy_amount_cur")
    private double buyAmountCur;

    @JsonProperty("netflow_usd")
    private double netflowUsd;

    @JsonProperty("netflow_amount")
    private double netflowAmount;

    @JsonProperty("buy_tx_count_cur")
    private int buyTxCountCur;

    @JsonProperty("sell_tx_count_cur")
    private int sellTxCountCur;

    @JsonProperty("wallet_tag_v2")
    private String walletTagV2;

    @JsonProperty("eth_balance")
    private String ethBalance;

    @JsonProperty("sol_balance")
    private String solBalance;

    @JsonProperty("trx_balance")
    private String trxBalance;

    private String balance;
    private double profit;

    @JsonProperty("realized_profit")
    private double realizedProfit;

    @JsonProperty("profit_change")
    private double profitChange;

    @JsonProperty("amount_percentage")
    private double amountPercentage;

    @JsonProperty("unrealized_profit")
    private double unrealizedProfit;

    @JsonProperty("unrealized_pnl")
    private Double unrealizedPnl;

    @JsonProperty("avg_cost")
    private double avgCost;

    @JsonProperty("avg_sold")
    private double avgSold;

    private List<String> tags;

    @JsonProperty("maker_token_tags")
    private List<String> makerTokenTags;

    private String name;
    private String avatar;

    @JsonProperty("twitter_username")
    private String twitterUsername;

    @JsonProperty("twitter_name")
    private String twitterName;

    @JsonProperty("tag_rank")
    private Map<String, Object> tagRank;

    @JsonProperty("last_active_timestamp")
    private long lastActiveTimestamp;

    @JsonProperty("created_at")
    private long createdAt;

    @JsonProperty("accu_amount")
    private double accuAmount;

    @JsonProperty("accu_cost")
    private double accuCost;

    private double cost;

    @JsonProperty("total_cost")
    private double totalCost;

    @JsonProperty("transfer_in")
    private boolean transferIn;

    @JsonProperty("is_new")
    private boolean isNew;

    @JsonProperty("native_transfer")
    private NativeTransfer nativeTransfer;

    @JsonProperty("is_suspicious")
    private boolean isSuspicious;
}
