package tests;

import org.testng.annotations.Test;

import Pages.BaseTest;
import Pages.CartPage;
import Pages.LoginPage;

public class AddToCartTest extends BaseTest {
	CartPage cp;
	LoginPage lp;
	
  @Test(priority = 5, groups = "Cart")
  public void TC_04() {
		test1 = report.createTest("Adding single item to the cart");
	  cp =new CartPage(driver);
	  
	  //Add Single Item to cart and verify the cart
	 cp.addSingleItemToCart();
	 //cp.removeItem();	  
  }
  
  @Test(priority = 6 , groups ="Cart")
  public void TC_05() 
  {
	  test1 = report.createTest("Adding multiple item to the cart");
	  cp = new CartPage(driver);
	  cp.addMultipleItemsToCart();
	  
  }
  
  @Test(priority = 7 , groups = "Cart")
  public void TC_06()
  {
	  cp = new CartPage(driver);
	  test1 = report.createTest("remove item from the cart");
	  
	  //remove items added
	  cp.removeItem();
  }
  
}
