package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ReservePage{
	
	WebDriver driver;
	
	public ReservePage(WebDriver driver) {
		this.driver = driver;
	}
	 
	final String selectFlight = "//td[text()='%s']/preceding-sibling::td[2]";
	
	public void selectFlight(String filterName) {
		
		System.out.println(String.format(selectFlight, filterName));
		driver.findElement(By.xpath(String.format(selectFlight, filterName))).click(); 
		System.out.println("Clicked");
		
	}

}
