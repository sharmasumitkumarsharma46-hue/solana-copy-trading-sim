package com.starter.solana.service.solscan.params;

import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TokenHistoricalPriceParams {
    @NonNull
    private String address;
    private List<String> time;
}