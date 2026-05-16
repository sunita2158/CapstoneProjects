package com.Generic;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class Utility {
	
	
		public static AppiumDriver driver;

	public static AppiumDriver createDriverSession() {
		
		// Set capabilities
		UiAutomator2Options option = new UiAutomator2Options();
		String path = System.getProperty("user.dir") + "//src//test//resources//ApiDemos-debug.apk";
	
		option.setCapability("appium:app", path);

		try {
			// Set server address
			URL url = new URI("http://0.0.0.0:4723").toURL();

			// Create driver session
			 driver = new AndroidDriver(url, option);
			System.out.println("Session Id : " + driver.getSessionId());
			
		} catch (Exception e) {
			System.out.println("Some Exception : " + e.getMessage());
		}
		return driver;
	}
}
