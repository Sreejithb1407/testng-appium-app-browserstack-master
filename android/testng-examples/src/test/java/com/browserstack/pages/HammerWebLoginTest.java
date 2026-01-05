package com.browserstack.pages;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class HammerWebLoginTest {

    private WebDriver driver;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void loginToHammer() {

        driver.get("https://services-sso.empirix.com/openam/XUI/?goto=https%3A%2F%2Fart.empirix.com%3A443%2Fart_dash#login/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@type='text' or @name='username']")
                )
        );

        WebElement password = driver.findElement(
                By.xpath("//input[@type='password']")
        );

        username.sendKeys(System.getenv("EMPIRIX_USER"));
        password.sendKeys(System.getenv("EMPIRIX_PASS"));

        driver.findElement(
                By.xpath("//button[@type='submit']")
        ).click();

        wait.until(ExpectedConditions.urlContains("art.empirix.com"));

        Assert.assertTrue(driver.getCurrentUrl().contains("art.empirix.com"),
                "Web login failed");
    }

    @AfterClass
    public void teardown() {
        driver.quit();
    }
}
