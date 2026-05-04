package com.starter.solana.service.solscan.exception;

public class DirectionException extends RuntimeException{
    public DirectionException() {
        super();
    }

    public DirectionException(String message) {
        super(message);
    }

    public DirectionException(String message, Throwable cause) {
        super(message, cause);
    }
}
