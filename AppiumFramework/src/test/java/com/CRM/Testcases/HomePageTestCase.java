package com.CRM.Testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.CRM.Pages.HomePage;

public class HomePageTestCase extends BaseClass {
	
  @Test (priority = 1)
  public void verifyUrl() {
	 
	  String actURL = hp.getCurrentUrl();
	  
	  Assert.assertTrue(actURL.contains("crm"), "Test Fail: URL Not Macth");
	  System.out.println("Test Pass : URL match!!");
  }
  
  @Test(priority = 2)
  public void verifyTitle() {
	  String actTitle = hp.getAppTitle();
	  Assert.assertTrue(actTitle.contains("Customer"), "Test Fails : Title not matched !! ");
	  System.out.println("Test pass : Title matched!!");
	  
  }
  @Test(priority =3)
  public void verifySignInLink() {
	  String nextPageUrl = hp.getstatusOfLink();
	  Assert.assertTrue(nextPageUrl.contains("login"),"Test fail : Login page not open");
	  System.out.println("Test pass : Login page Opened!!");
	  
  }
}
