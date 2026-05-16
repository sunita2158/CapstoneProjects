package tests;

import org.testng.annotations.Test;


import Pages.BaseTest;
import Pages.LoginPage;

public class LoginTest extends BaseTest {
	LoginPage lp;

	@Test(priority = 3, groups = "Login")
	public void TC_01() {
		test1 = report.createTest("Click signin");
		//Login with valid credentials 
		lp = new LoginPage(driver);
		//Login with valid credentials
		lp.logIn();
	}
	
	@Test(priority = 1, groups = "Login")
	public void TC_02()
	{
		test1 = report.createTest("Login test with valid testData");
		lp = new LoginPage(driver);
		//click on signin link
		lp.clickSignIn();
		
		//Login with invalid credentials
		lp.loginInvalidCredentials();
	}
	
	@Test(priority = 2, groups = "Login")
	public void TC_03()
	{
		test1 = report.createTest("Login test with Invalid testData");
		lp = new LoginPage(driver);
		lp.loginWithEmptyPassword();
	}
	
	


}
