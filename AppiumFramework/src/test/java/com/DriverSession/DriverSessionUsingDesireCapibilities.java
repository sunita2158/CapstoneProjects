package com.DriverSession;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class DriverSessionUsingDesireCapibilities {
  @Test
  public void testDriverSession() throws MalformedURLException, URISyntaxException {
	  
	  //set the capabilities
	  DesiredCapabilities cap = new DesiredCapabilities();
	  cap.setCapability("platformName", "Andriod");
	  cap.setCapability("appium:automationName","UiAutomator2");
	  cap.setCapability("appium:deviceName" , "pixel_4");
	  cap.setCapability("appium:udid", "emulator-5554");
	  String path = System.getProperty("user.dir")+"//src//test//resources//ApiDemos-debug.apk";
	  cap.setCapability("appium:app", path);
	  
	   //server address
	  URL url = new URI("http://0.0.0.0:4723").toURL();
	  
	  //create Appium driver session
	   AppiumDriver driver = new AndroidDriver(url,cap);
	  
	  System.out.println("Session Id is: "+ driver.getSessionId());
  }
}
