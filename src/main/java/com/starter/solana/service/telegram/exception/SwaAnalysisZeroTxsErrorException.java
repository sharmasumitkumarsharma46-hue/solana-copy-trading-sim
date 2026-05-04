package com.starter.solana.service.telegram.exception;

public class SwaAnalysisZeroTxsErrorException extends RuntimeException {
    public SwaAnalysisZeroTxsErrorException(String message) {
        super(message);
    }
}
