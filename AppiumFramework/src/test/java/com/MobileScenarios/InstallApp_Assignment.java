package com.MobileScenarios;

import org.testng.annotations.Test;

import com.Generic.Utility;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class InstallApp_Assignment {
  @Test
  public void testInstallation() throws InterruptedException {
	  
	  //Create driver session
	  AppiumDriver driver = Utility.createDriverSession();
	  
	  //Get package name
	 String appPackage = ((AndroidDriver)driver).getCurrentPackage();
	  Thread.sleep(2000);
	  
		 //Install App
		 Thread.sleep(2000);
		 String path = System.getProperty("user.dir") + "\\src\\test\\resources\\ApiDemos-debug.apk";
		 ((AndroidDriver)driver).installApp(path);
		 System.out.println("After  installation Current status of application : " + ((AndroidDriver)driver).queryAppState(appPackage));
  }
}
