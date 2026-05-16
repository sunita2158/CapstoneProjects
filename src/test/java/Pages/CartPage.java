package Pages;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import Utils.ConfigReader;
import Utils.WebDriverFactory;

public class CartPage extends WebDriverFactory {

	public CartPage(WebDriver driver) {
		super(driver);
	}
	
	final By addToCart = By.xpath("//*[@id=\"7\"]/div[4]");
	final By addOneMoretoCart = By.xpath("//*[@id=\"10\"]/div[4]");
	final By numberOfItemsAdded = By.xpath("//*[@id=\"__next\"]/div/div/div[2]/div[2]/div[1]/span[1]/span");

	final By removeItemsL = By.xpath("//*[@id=\"__next\"]/div/div/div[2]/div[2]/div[2]/div/div[1]");
	
	final By openSlider = By.xpath("//*[@id=\"__next\"]/div/div/div[2]/span/span");
	final By checkOut = By.xpath("//*[@id=\"__next\"]/div/div/div[2]/div[2]/div[3]/div[3]");
	
	//Details locators to place order
	final By firstName = By.id("firstNameInput");
	final By lastName = By.id("lastNameInput");
	final By address = By.id("addressLine1Input");
	final By state = By.id("provinceInput");
	final By postalCode = By.id("postCodeInput");
	final By submit = By.id("checkout-shipping-continue");
	
	//Order confirmation message
	final By succesfullMsg = By.id("confirmation-message");
														
														

	public void addSingleItemToCart()
	{
		click(addToCart);
		Assert.assertEquals(getElement(numberOfItemsAdded), "1"); 
		click(removeItemsL); 
		
	}
	
	public void addMultipleItemsToCart()
	{
		click(addToCart);
		click(addOneMoretoCart);
		Assert.assertEquals(getElement(numberOfItemsAdded), "2");
		
	}
	
	String noOfItemsBefore;
	String noOfItemsAfter;
	public void removeItem()
	{
		noOfItemsBefore = getElement(numberOfItemsAdded);
		int number = Integer.parseInt(noOfItemsBefore);
		System.out.println("Before removing : "+number);
		
		click(removeItemsL); 
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		noOfItemsAfter = getElement(numberOfItemsAdded);
		int numberAfter =  Integer.parseInt(noOfItemsAfter);
		number = number - numberAfter;
		System.out.println("After Removing : " +number);
		
		Assert.assertEquals(Integer.parseInt(getElement(numberOfItemsAdded)) , number);
	}
	
	public void checkOutWitoutItems()
	{
		//Open the slider
		click(openSlider);
		System.out.println("Slider Opened !!");
		
		Assert.assertEquals(getElement(checkOut), "CONTINUE SHOPPING");
		
		System.out.println("Can not checkout without items added..!!");
	}
	
	public void placeOrders()
	{
		click(checkOut);
		
		//Enter User name
		type(firstName,"Sunita");
		type(lastName,"M");
		type(address,"Hospete");
		type(state,"Karnataka");
		type(postalCode,"583232");
		
		//Submit details
		click(submit);
		
		Assert.assertEquals(getElement(succesfullMsg), "Your Order has been successfully placed.","Unable to place the order ");
		System.out.println("Order placed successfully : " + getElement(succesfullMsg));
		
	}

}
