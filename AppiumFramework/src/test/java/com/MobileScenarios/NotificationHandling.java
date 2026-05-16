package com.MobileScenarios;

import org.testng.annotations.Test;

import com.Generic.Utility;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class NotificationHandling {
  @Test
  public void testNotification() throws InterruptedException {
	  //Create Appium driver session
	  AppiumDriver driver =Utility.createDriverSession();
	  //Open Notification from the device
	  
	(( AndroidDriver)driver).openNotifications();
	Thread.sleep(2000);
	//Get header of the notification
	String header =  driver.findElement(AppiumBy.id("android:id/app_name_text")).getText();
	System.out.println("Header of the notification is : " + header);
	
	String bigText = driver.findElement(AppiumBy.id("android:id/big_text")).getText();
	System.out.println("Big tect in the notification is  : " + bigText);
  }
}
