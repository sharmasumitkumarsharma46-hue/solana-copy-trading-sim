package com.starter.solana.service.helius.annotation;

import com.google.common.util.concurrent.RateLimiter;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class HeliusRateLimitAspect {
    private static final RateLimiter rateLimiter = RateLimiter.create(1);
    
    @Around("@annotation(HeliusRateLimit)")
    public Object limitRate(ProceedingJoinPoint joinPoint) throws Throwable {
        rateLimiter.acquire();
        return joinPoint.proceed();
    }
}