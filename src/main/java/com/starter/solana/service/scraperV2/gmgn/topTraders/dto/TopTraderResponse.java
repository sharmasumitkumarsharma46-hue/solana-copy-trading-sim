package com.starter.solana.service.scraperV2.gmgn.topTraders.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class TopTraderResponse {
    private int code;
    private String msg;
    private List<TopTraderData> data;
}
