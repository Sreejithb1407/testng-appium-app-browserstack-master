package com.browserstack;

import java.net.URL;

import org.openqa.selenium.MutableCapabilities;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.browserstack.pages.MobileApp;
import com.browserstack.utils.ExtentManager;
import com.browserstack.utils.ScreenshotUtil;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class AppiumTest {

    protected AndroidDriver driver;
    protected MobileApp mobileApp;

    protected ExtentReports extent;
    protected ExtentTest test;

    @SuppressWarnings("deprecation")
    @BeforeMethod(alwaysRun = true)
    public void setUp() throws Exception {

        // Initialize Extent report
        extent = ExtentManager.getReport();
        test = extent.createTest(getClass().getSimpleName());

        // Appium driver setup
        MutableCapabilities capabilities = new UiAutomator2Options();
        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723/wd/hub"),
                capabilities);

        // Initialize page object
        mobileApp = new MobileApp(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        // Capture screenshot and log result
        try {
            String screenshotPath = ScreenshotUtil.capture(driver, result.getName());

            if (result.getStatus() == ITestResult.FAILURE) {
                test.fail(result.getThrowable());
                if (screenshotPath != null) {
                    test.addScreenCaptureFromPath(screenshotPath);
                }
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                if (screenshotPath != null) {
                    test.pass("Test passed",
                        com.aventstack.extentreports.MediaEntityBuilder
                            .createScreenCaptureFromPath(screenshotPath)
                            .build());
                } else {
                    test.pass("Test passed");
                }
            } else if (result.getStatus() == ITestResult.SKIP) {
                test.skip("Test skipped: " + result.getThrowable());
            }
        } catch (Exception e) {
            test.warning("Error while attaching screenshot: " + e.getMessage());
        }

        // Quit driver safely
        if (driver != null) {
            driver.quit();
        }

        // Flush the Extent report
        if (extent != null) {
            extent.flush();
        }
    }
}
