package com.MobileScenarios;

import java.time.Duration;

import org.testng.annotations.Test;

import com.Generic.Utility;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class ApplicationManagement {
  @Test
  public void testAppManagement() throws InterruptedException {
	  //Create driver session
	  AppiumDriver driver = Utility.createDriverSession();
	  
	  //Get package name
	 String appPackage = ((AndroidDriver)driver).getCurrentPackage();
	  Thread.sleep(2000);
	 //terminate app
	 System.out.println("Before terminate Current status of application : " + ((AndroidDriver)driver).queryAppState(appPackage));
	 ((AndroidDriver)driver).terminateApp(appPackage);
	 System.out.println("After terminate Current status of application : " + ((AndroidDriver)driver).queryAppState(appPackage));
	 
	 //Activate the application
	 Thread.sleep(2000);
	 ((AndroidDriver)driver).activateApp(appPackage);
	 System.out.println("After activate Current status of application : " + ((AndroidDriver)driver).queryAppState(appPackage));

	 //Un-install the app
	 Thread.sleep(2000);

	 ((AndroidDriver)driver).removeApp(appPackage);
	 System.out.println("After un installed Current status of application : " + ((AndroidDriver)driver).queryAppState(appPackage));

	 //Install App
	 Thread.sleep(2000);
	 String path = System.getProperty("user.dir") + "\\src\\test\\resources\\ApiDemos-debug.apk";
	 ((AndroidDriver)driver).installApp(path);
	 System.out.println("After  installation Current status of application : " + ((AndroidDriver)driver).queryAppState(appPackage));
	 
	 //Activate App
	 Thread.sleep(2000);
	 ((AndroidDriver)driver).activateApp(appPackage);
	 System.out.println("After  activated Current status of application : " + ((AndroidDriver)driver).queryAppState(appPackage));
	 
	 //Run in background 
	 Thread.sleep(2000);
	 ((AndroidDriver)driver).runAppInBackground(Duration.ofSeconds(4));
	 System.out.println("After  background execution Current status of application : " + ((AndroidDriver)driver).queryAppState(appPackage));

  }
}
