package com.browserstack.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.appium.java_client.AppiumDriver;

public abstract class BasePage {

    protected AppiumDriver driver;
    protected WebDriverWait wait;
    protected Logger log = LoggerFactory.getLogger(getClass());

    protected BasePage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    protected void click(By locator) {
        log.info("Clicking {}", locator);
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        log.info("Typing [{}] into {}", text, locator);
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator))
            .sendKeys(text);
    }
}
