package com.starter.solana.service.selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
public class ScrollService {
    public void scrollDown(WebDriver driver, int xOffset, int yOffset) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement scrollBar = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector(".g-table-tbody-virtual-scrollbar-vertical")
        ));
        WebElement scrollThumb = scrollBar.findElement(By.cssSelector(".g-table-tbody-virtual-scrollbar-thumb"));
        Actions actions = new Actions(driver);
        actions.moveToElement(scrollThumb)
              .clickAndHold()
              .moveByOffset(xOffset, yOffset)
              .release()
              .build()
              .perform();
    }

    public void scrollDownJs(WebDriver driver, int pixels) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".g-table-tbody-virtual-holder")));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        String script = """
                    const container = document.querySelector('.g-table-tbody-virtual-holder');
                    container.scrollBy(0, arguments[0]);
                """;

        js.executeScript(script, pixels);
    }

}