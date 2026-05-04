package com.starter.solana.service.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.springframework.stereotype.Component;

@Component
public class ClickService {
    public void clickOnClosePopupSelector(WebDriver driver) {
        String cssSelector = ".button[aria-label='Close']";
        clickOn(driver, cssSelector);
    }

    private void clickOn(WebDriver driver, String cssSelector) {
        try {
            WebElement closeButton = driver.findElement(By.cssSelector(cssSelector));
            closeButton.click();
        } catch (NoSuchElementException ignored) {}
    }
}