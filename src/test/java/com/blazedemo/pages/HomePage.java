package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class HomePage {
	
	WebDriver driver;
	
	
	
	public HomePage(WebDriver driver){
	
		this.driver = driver;
	}
		final static By departure = By.name("fromPort");
		final static By destination = By.name("toPort");
		final static By findFlights = By.cssSelector("input[value='Find Flights']");
		
		public void verifyHomePage() {
			
		Assert.assertTrue(driver.findElement(departure).isDisplayed(),"Home page not displayed");
			
			
		}
		
		String departureSelected;
		String DestSelected;
		public  void searchFlights(String from, String to) {
			Select selectDep = new Select(driver.findElement(departure));//.selectByVisibleText(from);
			selectDep.selectByVisibleText(from);
			//Get selected Departure to validate 
			departureSelected = selectDep.getFirstSelectedOption().getText();
			
			Select selectDest = new Select(driver.findElement(destination));//.selectByVisibleText(to);
			selectDest.selectByVisibleText(to);
			//Get selected destination to validate
			DestSelected = selectDep.getFirstSelectedOption().getText();
			
			
			driver.findElement(findFlights).click();
			
			System.out.println("Get current url : " + driver.getCurrentUrl());
		}
		
		public void sameDeptAndDestCity() 
		{			
			Assert.assertEquals(departureSelected, DestSelected,"Both destination and departure are equal !!");
			
		}
}
