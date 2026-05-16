package com.CRM.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.CRM.Utility.Utility;

public class HomePage {
	// encapsulation = private data + public method
	private WebDriver driver;
	
	//initialize driver 
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}
	//Data member (locators)
	private By link = By.linkText("Sign In");
	
	//Methods (functionality to test)
	public String getCurrentUrl() {
		
		return driver.getCurrentUrl();
		
	}
	
	public String getAppTitle() {
		return driver.getTitle();
	}
	
	public String getstatusOfLink() {
		Utility.getScreenShot(driver);
		driver.findElement(link).click();
		return driver.getCurrentUrl();
	}
}
