package com.starter.solana.service.solscan;

import com.starter.solana.service.solscan.exception.DirectionException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class SolscanUtil {

    @Value("${solscan.token.sol}")
    private String sol;

    @Value("${solscan.token.wsol}")
    private String wsol;

    public BigDecimal getSolAmount(String sendToken, Integer sendDecimal, Long sendAmount,  String receiveToken, Integer receiveDecimal, Long receiveAmount) {
        boolean buyDirection = isBuyDirection(sendToken, receiveToken);

        if (buyDirection) {
            return new BigDecimal(sendAmount)
                    .divide(BigDecimal.TEN.pow(sendDecimal), 32, RoundingMode.HALF_UP);
        }
        else {
            return new BigDecimal(receiveAmount)
                    .divide(BigDecimal.TEN.pow(receiveDecimal), 32, RoundingMode.HALF_UP);
        }

    }

    public boolean isBuyDirection(String sendToken, String receiveToken) {
        if (sendToken.equalsIgnoreCase(sol) || sendToken.equalsIgnoreCase(wsol))
            return true;
        else if (receiveToken.equalsIgnoreCase(sol) || receiveToken.equalsIgnoreCase(wsol))
            return false;
        else
            throw new DirectionException("Invalid token pair: swap does not involve SOL or WSOL");
    }
}
