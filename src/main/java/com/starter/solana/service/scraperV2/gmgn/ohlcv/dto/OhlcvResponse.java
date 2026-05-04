package com.starter.solana.service.scraperV2.gmgn.ohlcv.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class OhlcvResponse {
    @JsonProperty("code")
    private int code;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("message")
    private String message;
    
    @JsonProperty("data")
    private OhlcvDataWrapper data;
}