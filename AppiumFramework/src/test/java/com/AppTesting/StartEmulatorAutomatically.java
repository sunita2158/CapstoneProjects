package com.AppTesting;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.testng.annotations.Test;

import com.Generic.ScreenshotUtil;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class StartEmulatorAutomatically {
  @Test
  public void testStartSessionAutomatically() throws MalformedURLException, URISyntaxException {
	  //Set capabilities
	  UiAutomator2Options option = new UiAutomator2Options();
	  String path = System.getProperty("user.dir")+"//src//test//resources//ApiDemos-debug.apk";
	   option.setCapability("appium:app", path);
	  option.setCapability("appium:avd", "Pixel_4");
	  option.setCapability("appium:avdLaunchTimeout", 240000);
	  
	  //Set address
	  URL url = new URI("http://0.0.0.0:4723").toURL();
	  
	  //Create driver session
	  AppiumDriver driver = new AndroidDriver(url,option);
	  System.out.println("Session id is : " + driver.getSessionId());
	  
	  ScreenshotUtil.getScreenshotUtil(driver, "APIDemo");
  }
}
