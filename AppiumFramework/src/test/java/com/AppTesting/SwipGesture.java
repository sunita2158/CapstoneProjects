package com.AppTesting;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import com.Generic.MobileUtility;
import com.Generic.Utility;
import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class SwipGesture {
  @Test
  public void testSwipeGesture() throws InterruptedException {
	  //Create session
	  AppiumDriver driver = Utility.createDriverSession();
	  
	  //View
	  driver.findElement(AppiumBy.accessibilityId("Views")).click();
	  //Gallery
	  driver.findElement(AppiumBy.accessibilityId("Gallery")).click();
	  //Photos
	  driver.findElement(AppiumBy.accessibilityId("1. Photos")).click();
	  //Area
	  WebElement area = driver.findElement(AppiumBy.id("io.appium.android.apis:id/gallery"));
	  
	  //swipeGesture
	  MobileUtility.swipeLeft(driver, area);
	  
	  Thread.sleep(2000);
	  
	  MobileUtility.swipeRight(driver, area);
	  
//	  driver.executeScript("mobile:swipeGesture", ImmutableMap.of(
//			  "elementId", ((RemoteWebElement)area).getId(),
//			  "direction", "left",
//			  "percent", 1.0
//			    ));
	   }
}
