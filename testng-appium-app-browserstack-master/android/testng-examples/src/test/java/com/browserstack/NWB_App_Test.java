package com.browserstack;

import java.time.Duration;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.browserstack.utils.TestUtils;

import io.appium.java_client.AppiumBy;

public class NWB_App_Test extends AppiumTest {
	
	private static final String PIN="1212";
	private static final String PASSWORD="testing123";

	
    @Test
    public void test() throws Exception {
      
    	WebElement acceptPrefButton = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.id("com.rbs.mobile.android.natwest.dev:id/pecr_accept")));
    	acceptPrefButton.click();
    	
    	WebElement threeDotButton = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.id("com.rbs.mobile.android.natwest.dev:id/main_content_menu")));
    	threeDotButton.click();
    			
    	WebElement settingsButton = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//*[@text='Settings']")));
    	settingsButton.click();
    	
    	WebElement configButton = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//*[@text='Configurable Info']")));
    	configButton.click();
    	
    	WebElement certPinCheckButton = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//*[@text='Certificate Pinning check']")));
    	certPinCheckButton.click();
    	
    	Thread.sleep(2000);
    	
    	WebElement falseButton = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.CheckedTextView[@resource-id=\"android:id/text1\" and @text=\"false\"]")));
    	falseButton.click();
    	
    	Thread.sleep(2000);
    	
    	driver.terminateApp("com.rbs.mobile.android.natwest.dev");
    	
    	Thread.sleep(2000);
    	
    	driver.activateApp("com.rbs.mobile.android.natwest.dev");
    	
    	WebElement exisitngAccountButton = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.id("com.rbs.mobile.android.natwest.dev:id/enrolment_intro_existing_customer_btn")));
    	exisitngAccountButton.click();
    	
    	WebElement nextButton = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//*[@text='Next']")));
    	nextButton.click();
    	
    	WebElement nextButton1 = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//*[@text='Next']")));
    	nextButton1.click();
    	
    	WebElement acceptContButton = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//*[@text='Accept and continue']")));
    	acceptContButton.click();
    	
    	WebElement insertTextElement = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.id("com.rbs.mobile.android.natwest.dev:id/customer_number_edit_text")));
    	insertTextElement.sendKeys("0101440763");
    	Thread.sleep(500);
    	
    	WebElement nextButton2 = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//*[@text='Continue']")));
    	nextButton2.click();
    	
    	Thread.sleep(5000);
    	
    	
    	String[] pinIds= {
    			"com.rbs.mobile.android.natwest.dev:id/pin1",
    			"com.rbs.mobile.android.natwest.dev:id/pin2",
    			"com.rbs.mobile.android.natwest.dev:id/pin3"
    	};
    	
    	String[] passwordIds= {
    			"com.rbs.mobile.android.natwest.dev:id/password1",
    			"com.rbs.mobile.android.natwest.dev:id/password2",
    			"com.rbs.mobile.android.natwest.dev:id/password3"
    	};
    	
    	for (String pinId : pinIds) {
    		WebElement pinElement = driver.findElement(AppiumBy.id(pinId));
    		String desc = pinElement.getAttribute("content-desc");
    		int digitIndex = TestUtils.extractIndex(desc);
    		char digit = PIN.charAt(digitIndex - 1);
    		pinElement.sendKeys(String.valueOf(digit));
    	}
    	
    	for (String passwordId : passwordIds) {
    		WebElement passwordElement = driver.findElement(AppiumBy.id(passwordId));
    		String desc = passwordElement.getAttribute("content-desc");
    		int charIndex = TestUtils.extractIndex(desc);
    		char character = PASSWORD.charAt(charIndex - 1);
    		passwordElement.sendKeys(String.valueOf(character));
    	}
    	
    	
    	WebElement nextButton3 = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//*[@text='Next']")));
    	nextButton3.click();
    	
    	WebElement confirmButton = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//*[@text='Confirm']")));
    	confirmButton.click();
    	
    	WebElement actCodeTextElement = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.id("com.rbs.mobile.android.natwest.dev:id/activation_code_edit_text")));
    	actCodeTextElement.sendKeys("134679");
    	Thread.sleep(500);
    	
    	WebElement nextButton4 = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//*[@text='Next']")));
    	nextButton4.click();
    	
    	WebElement passCodeTextElement = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.id("com.rbs.mobile.android.natwest.dev:id/passcode_edit_text")));
    	passCodeTextElement.sendKeys("13579");
    	Thread.sleep(500);
    	
    	WebElement passCodeTextElement2 = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.id("com.rbs.mobile.android.natwest.dev:id/passcode_repeat_edit_text")));
    	passCodeTextElement2.sendKeys("13579");
    	Thread.sleep(500);
    	
//    	WebElement confirmPassCodeButton = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
//    	ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//*[@text='Confirm new app passcode']")));
//    	confirmPassCodeButton.click();
    	
    	WebElement nextButton5 = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.id("com.rbs.mobile.android.natwest.dev:id/next")));
    	nextButton5.click();
    	
    	WebElement passCodeTextElement3 = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.id("com.rbs.mobile.android.natwest.dev:id/reg_login_edit_text")));
    	passCodeTextElement3.sendKeys("13579");
    	Thread.sleep(500);
    	
    	WebElement login = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//*[@text='Login']")));
    	login.click();
    	
    	WebElement save = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//*[@text='Save']")));
    	save.click();
    	
    	WebElement notNowButton = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//*[@text='Not now']")));
    	if(notNowButton.isDisplayed()) {
    		notNowButton.click();
    	}
    	
    	WebElement AccountText = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(30)).until(
    	ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//*[@text='Accounts']")));
    	AccountText.isDisplayed();
    	
    }
}
