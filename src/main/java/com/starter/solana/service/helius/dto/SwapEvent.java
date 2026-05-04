package com.starter.solana.service.helius.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class SwapEvent {
    private NativeSwapInfo nativeInput;
    private NativeSwapInfo nativeOutput;
    private List<TokenSwapInfo> tokenInputs;
    private List<TokenSwapInfo> tokenOutputs;
    private List<NativeFee> nativeFees;
    private List<TokenFee> tokenFees;
    private List<InnerSwap> innerSwaps;
}