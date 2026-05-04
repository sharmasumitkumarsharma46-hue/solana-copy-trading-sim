package com.starter.solana.service.selenium.scroll;

import com.starter.solana.service.selenium.ScrollService;
import org.openqa.selenium.WebDriver;

public class RegularFastScrollStrategy implements ScrollStrategy {
    @Override
    public void initialScroll(WebDriver driver, ScrollService scrollService) {
        scrollService.scrollDown(driver, 0, 100);
    }

    @Override
    public void scrollBack(WebDriver driver, ScrollService scrollService) {
        scrollService.scrollDown(driver, 0, -100);
    }

    @Override
    public void scroll(WebDriver driver, ScrollService scrollService) {
        scrollService.scrollDown(driver, 0, 100);
    }

    @Override
    public int getWaitTime() {
        return 100;
    }
}
