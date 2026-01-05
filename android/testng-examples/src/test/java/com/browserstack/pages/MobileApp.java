package com.browserstack.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.browserstack.utils.PropertyUtils;
import com.browserstack.utils.TestUtils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class MobileApp extends BasePage {

    private static final String PIN = "1212";
    private static final String PASSWORD = "testing123";

    public MobileApp(AppiumDriver driver) {
        super(driver);
    }

    // ---------------- Helper Method for Dynamic Wait ----------------
    public WebElement waitForElement(By locator, int timeoutInSec) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(timeoutInSec))
                    .until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (Exception e) {
            throw new RuntimeException("Element not found: " + locator, e);
        }
    }

 // ---------------- SYSTEM NOTIFICATION WAIT (OUTSIDE APP) ----------------
    public void waitForSystemNotification(String titleText, String bodyPartialText, int maxWaitMinutes) {

        AndroidDriver androidDriver = (AndroidDriver) driver;

        long endTime = System.currentTimeMillis()
                + Duration.ofMinutes(maxWaitMinutes).toMillis();

        By titleLocator = By.xpath(
                "//android.widget.TextView[contains(@text,'" + titleText + "')]"
        );

        By bodyLocator = By.xpath(
                "//android.widget.TextView[contains(@text,'" + bodyPartialText + "')]"
        );

        while (System.currentTimeMillis() < endTime) {
            try {
                // Open Android notification shade
                androidDriver.openNotifications();

                boolean titleFound = androidDriver.findElements(titleLocator).size() > 0;
                boolean bodyFound  = androidDriver.findElements(bodyLocator).size() > 0;

                if (titleFound && bodyFound) {
                    // Optional: click notification
                    androidDriver.findElement(titleLocator).click();
                    return;
                }

            } catch (Exception ignored) {
                // Common on BrowserStack / real devices
            }

            try {
                // Keep session alive (important for BrowserStack)
                androidDriver.getPageSource();
                Thread.sleep(5000); // poll every 5 seconds
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Notification wait interrupted", e);
            }
        }

        throw new RuntimeException(
                "System notification not received within "
                        + maxWaitMinutes + " minutes. "
                        + "Expected title: [" + titleText + "] "
                        + "and body containing: [" + bodyPartialText + "]"
        );
    }

    // ---------------- Full NWB Login Flow ----------------
    public void login() {
        try {
            // ---------------- Initial Setup ----------------
            click(PropertyUtils.getLocator("accept_pref"));
            click(PropertyUtils.getLocator("three_dot_button"));
            click(PropertyUtils.getLocator("settings_button"));
            click(PropertyUtils.getLocator("config_info_button"));
            click(PropertyUtils.getLocator("cert_pin_check_button"));
            click(PropertyUtils.getLocator("false_option"));

            // Terminate and reactivate app
            ((AndroidDriver) driver)
                    .terminateApp("com.rbs.mobile.android.natwest.dev");
            Thread.sleep(2000);
            ((AndroidDriver) driver)
                    .activateApp("com.rbs.mobile.android.natwest.dev");

            // ---------------- Customer Enrollment ----------------
            click(PropertyUtils.getLocator("existing_customer"));
            click(PropertyUtils.getLocator("next_button"));
            click(PropertyUtils.getLocator("next_button"));
            click(PropertyUtils.getLocator("accept_continue"));

            type(PropertyUtils.getLocator("customer_number"), "0101440763");
            click(PropertyUtils.getLocator("continue_button"));

            // ---------------- Enter PIN ----------------
            enterPin();

            // ---------------- Enter Password ----------------
            enterPassword();

            click(PropertyUtils.getLocator("next_button"));
            click(PropertyUtils.getLocator("confirm_button"));

            // ---------------- Activation Code ----------------
            type(PropertyUtils.getLocator("activation_code"), "134679");
            click(PropertyUtils.getLocator("next_button"));

            // ---------------- Passcode Setup ----------------
            type(PropertyUtils.getLocator("passcode"), "13579");
            type(PropertyUtils.getLocator("passcode_repeat"), "13579");
            click(PropertyUtils.getLocator("confirm_new_passcode"));

            // ---------------- Login Passcode ----------------
            type(PropertyUtils.getLocator("login_passcode"), "13579");
            click(PropertyUtils.getLocator("login_button"));

            // ---------------- Final Steps ----------------
            click(PropertyUtils.getLocator("save_button"));

            WebElement notNowButton =
                    waitForElement(PropertyUtils.getLocator("not_now_button"), 15);
            if (notNowButton.isDisplayed()) {
                notNowButton.click();
            }

            waitForElement(PropertyUtils.getLocator("accounts_text"), 20)
                    .isDisplayed();

        } catch (Exception e) {
            throw new RuntimeException("Login flow failed", e);
        }
    }

    // ---------------- Enter PIN ----------------
    private void enterPin() {
        for (int i = 1; i <= 3; i++) {
            By locator = PropertyUtils.getLocator("pin" + i);
            WebElement el = waitForElement(locator, 20);
            int index = TestUtils.extractIndex(el.getAttribute("content-desc"));
            el.sendKeys(String.valueOf(PIN.charAt(index - 1)));
        }
    }

    // ---------------- Enter Password ----------------
    private void enterPassword() {
        for (int i = 1; i <= 3; i++) {
            By locator = PropertyUtils.getLocator("password" + i);
            WebElement el = waitForElement(locator, 20);
            int index = TestUtils.extractIndex(el.getAttribute("content-desc"));
            el.sendKeys(String.valueOf(PASSWORD.charAt(index - 1)));
        }
    }
}