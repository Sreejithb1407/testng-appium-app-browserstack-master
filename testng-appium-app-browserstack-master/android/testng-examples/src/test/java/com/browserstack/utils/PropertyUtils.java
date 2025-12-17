package com.browserstack.utils;

import java.io.InputStream;
import java.util.Properties;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;

public class PropertyUtils {

    private static Properties props = new Properties();

    static {
        try (InputStream is =
                PropertyUtils.class.getClassLoader().getResourceAsStream("locators.properties")) {
            props.load(is);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load locators.properties");
        }
    }

    public static By getLocator(String key) {
        String value = props.getProperty(key);
        String[] parts = value.split(":", 2);

        return switch (parts[0]) {
            case "id" -> AppiumBy.id(parts[1]);
            case "xpath" -> AppiumBy.xpath(parts[1]);
            default -> throw new IllegalArgumentException("Invalid locator type");
        };
    }
}
