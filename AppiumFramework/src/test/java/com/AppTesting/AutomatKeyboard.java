package com.AppTesting;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.Generic.MobileUtility;
import com.Generic.Utility;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class AutomatKeyboard {
  @Test
  public void tetsKeyEvents() {
	  AppiumDriver driver = Utility.createDriverSession();
	  
	  //views
	  driver.findElement(AppiumBy.accessibilityId("Views")).click();
	  
	  //Scroll down
	  
	  WebElement  area=driver.findElement(AppiumBy.id("android:id/list"));
	  MobileUtility.scrollDownUptoCount(driver, area, 2);
	  
	  //Text field
	  driver.findElement(AppiumBy.accessibilityId("TextFields")).click();
	  
	  //Edit
	  driver.findElement(AppiumBy.id("io.appium.android.apis:id/edit"));
	  //.sendKeys("Hello everyone"); //Type using Selenium Automation
	  
	  //Type using Android 
	 (( AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.T));
	 (( AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.E));
	 (( AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.S));
	 (( AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.T));
	 (( AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.I));
	 (( AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.N));
	 (( AndroidDriver)driver).pressKey(new KeyEvent(AndroidKey.G));
	  
	  
  }
}
