package com.AppTesting;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import com.Generic.MobileUtility;
import com.Generic.Utility;
import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class ScrollGesture {
	@Test
	public void testScrollGesture() throws InterruptedException {

		// Create Appium driver session
		AppiumDriver driver = Utility.createDriverSession();

		// Views
		driver.findElement(AppiumBy.accessibilityId("Views")).click();

		// element

		WebElement pageArea = driver.findElement(AppiumBy.id("android:id/list"));

		// mobile:ScrollGesture

		/*
		 * driver.executeScript("mobile:scrollGesture", ImmutableMap.of( "elementId",
		 * ((RemoteWebElement)pageArea).getId(), "direction","down", "percent", 1.0
		 * 
		 * ));
		 */

//       MobileUtility.scrollDown(driver, pageArea);
//	  
//	  Thread.sleep(2000);
//	  
//	  MobileUtility.scrollUp(driver, pageArea);

		MobileUtility.scrollDownUptoCount(driver, pageArea, 3);

	}
}
