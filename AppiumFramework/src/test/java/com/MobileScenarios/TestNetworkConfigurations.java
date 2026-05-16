package com.MobileScenarios;

import org.testng.annotations.Test;

import com.Generic.Utility;

import io.appium.java_client.AppiumDriver;
//import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidDriver;

public class TestNetworkConfigurations {
  @Test
  public void testToggleSetup() {
	  //Create Appium driver session
	AppiumDriver driver =  Utility.createDriverSession();
	
//toogle WIFI Setup
	
	System.out.println("Current status of wifi is :  ON");
	
	//Togle WIFI
	((AndroidDriver)driver).toggleWifi();
   //	ON-->OFF
	System.out.println("Current status of wifi is :  OFF");
	
	((AndroidDriver)driver).toggleWifi();
	//OFF-->ON
	System.out.println("Current status of wifi is :  ON");
	
	
	
  }
  
  @Test 
  public void testToggleData() {
	  
	  //create driver session
		AppiumDriver driver = Utility.createDriverSession();
		
		//Toggle mobiledata
		System.out.println("Current status of data is :  ON");
		
		((AndroidDriver)driver).toggleData();
		System.out.println("Current status of data is :  OFF");	
  }
  
  @Test
  public void testAirPlaneMode() {
  	
  	//Create driver session
	  AppiumDriver driver = Utility.createDriverSession();
	  
	  //Toggle airplane mode
	  System.out.println("Current airplane mode is OFF");
	  
	  ((AndroidDriver)driver).toggleAirplaneMode();
  	
	  System.out.println("Current airplane mode is ON");
  }

}
