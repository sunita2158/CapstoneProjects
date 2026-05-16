package com.AppTesting;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.Generic.Utility;
import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class DragGesture {
  @Test
  public void dragGesture() {
	  AppiumDriver driver = Utility.createDriverSession();
	  
	  //Views
	  driver.findElement(AppiumBy.accessibilityId("Views")).click();
	  //Drag n drop
	  driver.findElement(AppiumBy.accessibilityId("Drag and Drop")).click();
	  
	  //Click dot
	 WebElement element = driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_dot_3"));
	  
	  //Use gesture
	  driver.executeScript("mobile:dragGesture", ImmutableMap.of(
			  "elementId", ((RemoteWebElement)element).getId(),
			  "endX", 819,
			  "endY" ,1142
			  ));
	  
	  String expectedMessage =  "Dropped!";
	  String acctualMsg = driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_result_text")).getText();
	  Assert.assertTrue(acctualMsg.contains(expectedMessage), "Test Failed");
	  
	  System.out.println("Test Passed");
  }
}
