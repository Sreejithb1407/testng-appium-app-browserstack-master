package com.browserstack.utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class ScreenshotUtil {

    /**
     * Capture screenshot and return saved path
     */
    public static String capture(AndroidDriver driver, String screenshotName) {
        try {
            if (driver == null) return null;

            // Timestamp for uniqueness
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String path = System.getProperty("user.dir") + "/screenshots/" + screenshotName + "_" + timestamp + ".png";

            // Capture screenshot
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(path);
            FileUtils.copyFile(src, dest);

            return path;
        } catch (IOException e) {
            System.out.println("Error capturing screenshot: " + e.getMessage());
            return null;
        }
    }
}
