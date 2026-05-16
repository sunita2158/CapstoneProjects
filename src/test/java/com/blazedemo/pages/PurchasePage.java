package com.blazedemo.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PurchasePage {
	
	WebDriver driver;
	
	public  PurchasePage(WebDriver driver) {
		this.driver =driver;
	}
	
	final static By inputName = By.id("inputName");
	final static By addressL = By.id("address");
	final static By cityL = By.id("city");
	final static By stateL = By.id("state");
	final static By zip = By.id("zipCode");
	final static By cardTypeL = By.id("cardType");
	final static By credit = By.id("creditCardNumber");
	final static By monthL = By.id("creditCardMonth");
	final static By yearL = By.id("creditCardYear");
	final static By nameOfCardL = By.id("nameOnCard");
	//Check Box
	final static By rememberMe = By.id("rememberMe");
	
	//Purchase Flight Button
	final static By purchaseFlight = By.xpath("//input[@value='Purchase Flight']");
	String cCNumber;
	
	public void fillData(String name, String address, String city, String state, String zipCode, String cardType, String CreditCardNumber, String month, String year, String nameOfCard) {
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		//Name
		wait.until(ExpectedConditions.visibilityOfElementLocated(inputName)).sendKeys(name);
		
		
		//Address
		driver.findElement(addressL).sendKeys(address);
		
		//City
		driver.findElement(cityL).sendKeys(city);
		
		//State
		driver.findElement(stateL).sendKeys(state);
		
		//Zip Code
		driver.findElement(zip).sendKeys(zipCode);
		
		//CardType
		new Select(driver.findElement(cardTypeL)).selectByVisibleText(cardType);
		
		//CreditCardNumber
		driver.findElement(credit).sendKeys(CreditCardNumber);
		cCNumber = CreditCardNumber;
		
		//Month
		driver.findElement(monthL).sendKeys(month);
		
		//Year
		driver.findElement(yearL).sendKeys(year);
		
		//Name Of Card
		driver.findElement(nameOfCardL).sendKeys(nameOfCard);
		
		
		//Check the check box
		WebElement checkbox = driver.findElement(rememberMe);
		if(!checkbox.isSelected()) 
		{
			checkbox.click();
		}
		
		
		
	}
	
	public void purchaseFlight() {
		
		//Before Clicking button
		System.out.println("Before button click");
		//Click Purchase Flight Button
		driver.findElement(purchaseFlight).click();
		System.out.println("Clicked Purchase Flight Button");
		
	}
	
	public void navigateBack() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		driver.navigate().to("https://blazedemo.com/purchase.php");
		wait.until(ExpectedConditions.visibilityOfElementLocated(inputName));
		driver.navigate().refresh();
	}
	
	public boolean isEmptyCreditCard()
	{
		if(cCNumber == null || cCNumber.isBlank() || cCNumber.isEmpty())
		{
			return true;
		}
		else {
		return false;
		}
	}
	
}
