package com.starter.solana.service.scraperV2.gmgn.ohlcv.dto;

import com.starter.solana.service.scraperV2.strategy.ScrapedData;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class OhlcvData implements ScrapedData {
    @JsonProperty("open")
    private double open;
    
    @JsonProperty("high")
    private double high;
    
    @JsonProperty("low")
    private double low;
    
    @JsonProperty("close")
    private double close;
    
    @JsonProperty("volume")
    private double volume;
    
    @JsonProperty("time")
    private long time;
}