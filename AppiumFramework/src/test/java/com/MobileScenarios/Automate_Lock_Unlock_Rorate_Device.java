package com.MobileScenarios;

import java.time.Duration;

import org.openqa.selenium.ScreenOrientation;
import org.testng.annotations.Test;

import com.Generic.Utility;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class Automate_Lock_Unlock_Rorate_Device {
  @Test
  public void testLockUnlockRotateDevice() throws InterruptedException {
	  
	  //Create driver session
	  AppiumDriver driver=Utility.createDriverSession();
	  
	  //Lock device
	 // ((AndroidDriver)driver).lockDevice(Duration.ofSeconds(2));
	  
	  //Lock the device
	  ((AndroidDriver)driver).lockDevice();
	  
	  Thread.sleep(2000);
	  
	  //Unlock the device
	  ((AndroidDriver)driver).unlockDevice();
	  
	  Thread.sleep(2000);
	  
	  ((AndroidDriver)driver).rotate(ScreenOrientation.LANDSCAPE);
	  
	  Thread.sleep(2000);
	  
	  ((AndroidDriver)driver).rotate(ScreenOrientation.PORTRAIT);
	  
  }
}
