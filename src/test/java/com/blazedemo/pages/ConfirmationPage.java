package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConfirmationPage {
	
	WebDriver driver;
	
	public  ConfirmationPage(WebDriver driver) {
		this.driver = driver;
	}
	
	final static By message = By.xpath("/html/body/div[2]/div/h1");
	final static By id = By.xpath("/html/body/div[2]/div/table/tbody/tr[1]/td[2]");
	
	public String verifyConfirmationMessage() {
		return driver.findElement(message).getText();
	}
	
	public boolean  verifyConfirmationId() {
		
		boolean isIdNull = false;
		String purchaseID =  driver.findElement(id).getText();
		
		if(purchaseID.isEmpty()) 
		{
			isIdNull = true;
		}
		
		return isIdNull;
	}

}
