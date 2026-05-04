package com.starter.solana.service.helius.exception;

public class HeliusApiException extends RuntimeException {
    public HeliusApiException(String message, Throwable cause) {
        super(message, cause);
    }
}