package com.starter.solana.service.selenium.scroll;

import com.starter.solana.service.selenium.ScrollService;
import org.openqa.selenium.WebDriver;

public interface ScrollStrategy {
    void initialScroll(WebDriver driver, ScrollService scrollService);
    void scrollBack(WebDriver driver, ScrollService scrollService);
    void scroll(WebDriver driver, ScrollService scrollService);
    int getWaitTime();
}
