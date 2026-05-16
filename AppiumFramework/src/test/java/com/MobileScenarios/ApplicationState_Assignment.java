package com.MobileScenarios;

import java.time.Duration;

import org.testng.annotations.Test;

import com.Generic.Utility;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class ApplicationState_Assignment {
  @Test
  public void testApplicationState() throws InterruptedException {
	  //Create driver session
	  AppiumDriver driver = Utility.createDriverSession();
	  
	  //Get package name
	 String appPackage = ((AndroidDriver)driver).getCurrentPackage();
	  Thread.sleep(2000);
	  
	  System.out.println("After activate Current status of application : " + ((AndroidDriver)driver).queryAppState(appPackage));
	  
	  //Run in background 
		 Thread.sleep(2000);
		 ((AndroidDriver)driver).runAppInBackground(Duration.ofSeconds(4));
		 System.out.println("After  background execution Current status of application : " + ((AndroidDriver)driver).queryAppState(appPackage));

	  
  }
}
