package com.AppTesting;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.Test;

import com.Generic.Utility;
import com.google.common.collect.ImmutableMap;
import com.google.errorprone.annotations.Immutable;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class ClickGesture {
  @Test
  public void testClickGesture() {
	  //Create appium driver session
	  
	  AppiumDriver driver= Utility.createDriverSession();
	  
	  //Using Element click Action
	  WebElement ele = driver.findElement(AppiumBy.accessibilityId("Views"));
//	  ele.click();
	  
	  //Using Click Gesture Action
	  driver.executeScript("mobile:clickGesture", ImmutableMap.of(
			  "elementId" , ((RemoteWebElement)ele).getId()
			  ));
	  System.out.println("Click Gesture is Completed!!");
  }
}
