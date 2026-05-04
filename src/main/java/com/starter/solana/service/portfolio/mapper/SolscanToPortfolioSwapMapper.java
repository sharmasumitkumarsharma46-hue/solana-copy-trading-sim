package com.starter.solana.service.portfolio.mapper;

import com.starter.solana.service.portfolio.model.PortfolioSwapTransaction;
import com.starter.solana.service.solscan.SolscanUtil;
import com.starter.solana.service.solscan.exception.DirectionException;
import com.starter.solana.service.solscan.response.WalletDefiActivityResponse;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

import static com.starter.solana.service.portfolio.model.PortfolioSwapTransaction.SwapDirection.*;

@Component
public class SolscanToPortfolioSwapMapper {

    private SolscanUtil solscanUtil;
    public SolscanToPortfolioSwapMapper(SolscanUtil solscanUtil) {
        this.solscanUtil = solscanUtil;
    }


    public PortfolioSwapTransaction map(WalletDefiActivityResponse.ActivityData solscanSwap) {
        return PortfolioSwapTransaction.builder()
                .transactionId(solscanSwap.getTrans_id())
                .blockNumber(solscanSwap.getBlock_id())
                .blockTimestampSec(solscanSwap.getBlock_time())
                .platforms(solscanSwap.getPlatform())
                .sources(solscanSwap.getSources())
                .fromTokenAddress(solscanSwap.getRouters().getToken1())
                .toTokenAddress(solscanSwap.getRouters().getToken2())
                .fromTokenAmount(calculateAmount(solscanSwap.getRouters().getAmount1(), solscanSwap.getRouters().getToken1_decimals()))
                .toTokenAmount(calculateAmount(solscanSwap.getRouters().getAmount2(), solscanSwap.getRouters().getToken2_decimals()))
                .direction(recognizeDirection(solscanSwap.getRouters().getToken1(), solscanSwap.getRouters().getToken2()))
                .dollarValue(solscanSwap.getValue())
                .build();
    }

    private BigDecimal calculateAmount(Long amount, Integer decimals) {
        return new BigDecimal(amount).movePointLeft(decimals);
    }

    private PortfolioSwapTransaction.SwapDirection recognizeDirection(String fromTokenAddress, String toTokenAddress) {
        try{
            if (solscanUtil.isBuyDirection(fromTokenAddress, toTokenAddress))
                return SOL_TO_TOKEN;
            else
                return TOKEN_TO_SOL;
        } catch (DirectionException e) {
            return TOKEN_TO_TOKEN;
        }
    }

}
