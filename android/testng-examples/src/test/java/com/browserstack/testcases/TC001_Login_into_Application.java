package com.browserstack.testcases;

import org.testng.annotations.Test;

import com.browserstack.AppiumTest;

public class TC001_Login_into_Application extends AppiumTest {
	
    @Test
    public void test() throws Exception {
    	mobileApp.login();
    	mobileApp.waitForSystemNotification(
    		    "NWB-DEV",
    		    "send a payment",
    		    10
    		);
        test.pass("Login successful");
    }  	
}