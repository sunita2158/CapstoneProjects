package com.MobileScenarios;

import org.testng.annotations.Test;
import com.Generic.Utility;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class UninstallApp_Assignment {
  @Test
  public void testUninstallingApp() throws InterruptedException {
	//Create driver session
	  AppiumDriver driver = Utility.createDriverSession();
	  
	  //Get package name
	 String appPackage = ((AndroidDriver)driver).getCurrentPackage();
	  Thread.sleep(2000);
	  
	  //Un-install the app
		 Thread.sleep(2000);

		 ((AndroidDriver)driver).removeApp(appPackage);
		 System.out.println("After un installed Current status of application : " + ((AndroidDriver)driver).queryAppState(appPackage));

  }
}
