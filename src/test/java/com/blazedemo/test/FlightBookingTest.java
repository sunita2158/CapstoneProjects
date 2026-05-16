package com.blazedemo.test;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.blazedemo.Utils.Base;
import com.blazedemo.pages.ConfirmationPage;
import com.blazedemo.pages.FlightPurchaseData;
import com.blazedemo.pages.HomePage;
import com.blazedemo.pages.PurchasePage;
import com.blazedemo.pages.ReservePage;

public class FlightBookingTest extends Base {
	
	HomePage hp;
	ReservePage rp;
	PurchasePage pp;
	ConfirmationPage cp;

	@Test(priority = 1, groups = "smoke")
	public void TC_01() {
		hp = new HomePage(driver);
		hp.verifyHomePage();
		
	}
	@Test(priority = 2, groups = "functional")
	public void TC_02() {
		hp = new HomePage(driver);
		hp.searchFlights("Paris", "Buenos Aires");
		Base.getScreenshot(driver, "HomePage");
		hp.sameDeptAndDestCity();
		
	}
	
	@Test(priority = 3, groups = "functional" )
	public void TC_03() {
		rp = new ReservePage(driver);
		rp.selectFlight("Lufthansa");
		
	}
	
	int index = 0;
	public static List<Boolean> isCreditCardBlankResults = new ArrayList<>();

	public static List<Boolean> creditCardNotContainsNum = new ArrayList<>();
	
	@Test(priority = 4, groups = "Datadriven", dataProvider = "flightData", dataProviderClass = FlightPurchaseData.class)
	public void TC_04(String name, String address, String city, String state, String zipCode, String cardType, String CreditCardNumber, String month, String year, String nameOfCard, boolean isLastRow) 
	{
		System.out.println("Purchase Page");
		pp = new PurchasePage(driver);
		pp.fillData(name, address, city, state, zipCode, cardType, CreditCardNumber, month, year, nameOfCard);
		
		//Validate Credit Card Number
		boolean isCCBlank = !(CreditCardNumber == null || CreditCardNumber.trim().isEmpty());
		isCreditCardBlankResults.add(isCCBlank);
		
		//Check credit card contains only numbers
		//Assert.assertTrue(CreditCardNumber.matches("\\d+"),"Credtic card should contain only numbers");
		boolean noNumsInCCN = !(CreditCardNumber.matches("//d"));
		creditCardNotContainsNum.add(noNumsInCCN);
		
		pp.purchaseFlight();
		if(!isLastRow) {
			pp.navigateBack();
		}
		else
		{
			System.out.println("This is the last row");
		}
	
	}
	@Test(priority = 5 , groups = "Datadriven")
	public void TC_05() 
	{
		cp = new ConfirmationPage(driver);
		String message = cp.verifyConfirmationMessage();
		boolean id = cp.verifyConfirmationId();
		Base.getScreenshot(driver, "ConfirmationPage");
		Assert.assertEquals(message, "Thank you for your purchase today!", "Test failed !!");
		System.out.println("Test Passed !!" + message);
		
		Assert.assertEquals(id, false);
		System.out.println("Test passed !!");
	}
	
	@Test(priority = 6, groups = "Negative", dependsOnMethods = "TC_04")
	public void TC_06() 
	{
		for(Boolean result : isCreditCardBlankResults)
		{
			Assert.assertTrue(result,"One of the credit card is blank !!");
		}

	}
	
	@Test(priority = 7, groups = "Negative", dependsOnMethods = "TC_04")
	public void invalidCreditCardChars() {
		for(Boolean result: creditCardNotContainsNum) 
		{
			Assert.assertTrue(result,"One of the credit card is not numeric");
		}
	}
	
	
}
