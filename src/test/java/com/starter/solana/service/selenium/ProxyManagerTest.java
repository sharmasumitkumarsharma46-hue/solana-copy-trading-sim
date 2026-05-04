package com.starter.solana.service.selenium;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProxyManagerTest {

    @Test
    void takeRandomProxy() {
        String firstProxy = ProxyManager.takeRandomProxy();
        String secondProxy = ProxyManager.takeRandomProxy();
        assertNotNull(firstProxy);
        assertNotNull(secondProxy);
        assertTrue(firstProxy.contains("http"));
        assertTrue(secondProxy.contains("http"));
        assertNotEquals(firstProxy, secondProxy);
    }
}