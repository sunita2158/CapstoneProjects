package tests;

import org.testng.annotations.Test;

import Pages.BaseTest;
import Pages.CartPage;
import Pages.LoginPage;

public class CheckoutTest extends BaseTest{
	LoginPage lp;
	CartPage cp;

  @Test(priority = 4 ,groups = "Cart")
  public void TC_08()
  {
	  lp = new LoginPage(driver);
	  lp.clickSignIn();
	  lp.logIn();
	  
	 cp = new CartPage(driver);
	  test1 = report.createTest("Checkout witout adding items to the cart");
	 cp.checkOutWitoutItems();
  }
  
  @Test(priority = 8, groups = "Cart")
  public void TC_07()
  {
	  cp = new CartPage(driver);
	  test1 = report.createTest("Place orders Test");
	  cp.addMultipleItemsToCart();
	  cp.placeOrders();
  }
}
