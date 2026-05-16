package com.DriverSession;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class DriverSessionUsingAppPackageAndAppActivity {
  @Test
  public void testSession() throws MalformedURLException, URISyntaxException {
	  //Set capabilities
	  UiAutomator2Options option = new UiAutomator2Options();
	  option.setCapability("appium:appPackage", "com.google.android.deskclock");
	  option.setCapability("appium:appActivity","com.android.deskclock.DeskClock");
	  
	  //set server Address
	  URL url = new URI("http://127.0.0.1:4723").toURL();
	  
	  //Create driver session
	  AppiumDriver driver = new AndroidDriver(url,option);
	  
	  System.out.println("Session id is : "+driver.getSessionId());
  }
  
}
