package com.CRM.Testcases;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.Assert;


public class LoginPageTestCase extends BaseClass{
	@BeforeClass
	public void pagesetup() {
		hp.getstatusOfLink();
	}
  @Test
  public void validateLogin() {
	 String url =  lp.doLogin("test@gmail.com", "somepass");
	  Assert.assertTrue(url.contains("customer"),"Login Fail !!");
	  System.out.println("Test pass: Login completed!!");
	  
  }
}
