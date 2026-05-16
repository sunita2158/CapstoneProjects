package com.AppTesting;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import com.Generic.ScreenshotUtil;
import com.Generic.Utility;
import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class LongClickGesture {
  @Test
  public void testLongClickGesture() throws InterruptedException {
	  AppiumDriver driver = Utility.createDriverSession();
	  Thread.sleep(1000);
	  
	  ScreenshotUtil.getScreenshotUtil(driver, "HomePage");
	  Thread.sleep(1000);
	  
	  //Views
	  driver.findElement(AppiumBy.accessibilityId("Views")).click();
	  ScreenshotUtil.getScreenshotUtil(driver, "ViewPage");
	  Thread.sleep(1000);
	  
	  //Drag n Drop
	  driver.findElement(AppiumBy.accessibilityId("Drag and Drop")).click();
	  ScreenshotUtil.getScreenshotUtil(driver, "DotPage");
	  Thread.sleep(1000);
	  
	  //Address of dot1
	  WebElement ele = driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_dot_1")) ;
	  
	  //mobile:LongClickGesture
	  driver.executeScript("mobile:longClickGesture", ImmutableMap.of(
			  "elementId", ((RemoteWebElement)ele).getId(),
			  "duration", 4000
			  ));
  }
}
