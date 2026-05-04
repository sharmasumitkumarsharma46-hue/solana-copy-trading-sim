package com.starter.solana.service.scraperV2;

import com.fasterxml.jackson.core.JsonProcessingException;

public class ScrapingException extends RuntimeException {
    public ScrapingException(String message, Throwable cause) {
        super(message, cause);
    }
}
