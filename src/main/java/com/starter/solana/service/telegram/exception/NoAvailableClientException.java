package com.starter.solana.service.telegram.exception;

import com.starter.solana.service.telegram.ClientType;
import lombok.Getter;

@Getter
public class NoAvailableClientException extends RuntimeException {
    private final ClientType clientType;

    public NoAvailableClientException(ClientType clientType) {
        super("No available clients of type: " + clientType);
        this.clientType = clientType;
    }

    public NoAvailableClientException(ClientType clientType, String message) {
        super(message);
        this.clientType = clientType;
    }

}