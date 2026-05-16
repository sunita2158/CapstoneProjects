package com.AppTesting;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.Generic.Utility;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class LocatorStrategies {
	@Test
	public void testLocators() {
		// Create Appium driver session
		AppiumDriver driver = Utility.createDriverSession();

		// Loctor1 by Accesibility ID
		WebElement ele1 = driver.findElement(AppiumBy.accessibilityId("Accessibility"));
		System.out.println("Element 1 is : " + ele1.getText());

		// Click the element
		ele1.click();

		// Come back to previous page
		driver.navigate().back();

		// Locator2 by -android uiautomator
		WebElement ele2 = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Animation\")"));
		System.out.println("Element number 2 is : " + ele2);

		// click the element
		ele2.click();

		// Come back to previous page
		driver.navigate().back();
		
		//Locator3 by xpath
		WebElement ele3 = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc=\"App\"]"));
		System.out.println("Element number 3 is : " + ele3.getText());
		
		//click the element 
		ele3.click();
		// Come back to previous page
		driver.navigate().back();
		
		//Locator4 by ClassName
		WebElement ele4 = driver.findElements(AppiumBy.className("android.widget.TextView")).get(5);
		System.out.println("Element number 4 is : " + ele4.getText());
		
		//Click 
		ele4.click();
		
		// Come back to previous page
		driver.navigate().back();
		
		//Locator5 by 
		WebElement ele5 = driver.findElements(AppiumBy.id("android:id/text1")).get(11);
		System.out.println("Element Number 5 is : " + ele5.getText());
		
		//Click
		ele5.click();
		// Come back to previous page
		driver.navigate().back();
		
	}
}
