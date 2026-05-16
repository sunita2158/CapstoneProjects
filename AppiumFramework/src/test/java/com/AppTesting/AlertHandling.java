package com.AppTesting;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.testng.annotations.Test;

import com.Generic.Utility;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class AlertHandling {
  @Test
  public void testAlert() throws InterruptedException {
	  
	  //create driver session
	  AppiumDriver driver = Utility.createDriverSession();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	  //App
	  driver.findElement(AppiumBy.accessibilityId("App")).click();
	  
	  //Alert dialog
	  driver.findElement(AppiumBy.accessibilityId("Alert Dialogs")).click();
	  
	  //Alert1
	  driver.findElement(AppiumBy.accessibilityId("OK Cancel dialog with a message")).click();
	  Thread.sleep(1000);
	  //alert handling
	   Alert alt = driver.switchTo().alert();
	 
	 System.out.println("Alert prompt is : "+ alt.getText());
	 
	 //Ok
	 alt.accept();
  }
}
