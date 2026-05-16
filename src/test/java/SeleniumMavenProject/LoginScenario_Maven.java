package SeleniumMavenProject;

import org.openqa.selenium.By;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import SeleniumProject.baseFunction;

public class LoginScenario_Maven extends baseFunction {
	
	@BeforeTest
	public void OpenChromeBrowser()
	{
		launchBrowser("chrome");
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	
	@AfterTest
	public void CloseChromeBrowser() {
		driver.quit();
	}
	
	@Test
	public void LogIn()
	{
		//Validate Login 
		//Send User name to User name field 
		driver.findElement(By.id("username")).sendKeys("student");
		
		//Send Password to password field 
		driver.findElement(By.id("password")).sendKeys("Password123");
		
		//Click submit button
		driver.findElement(By.id("submit")).click();
		
		String message =  driver.findElement(By.xpath("//*[@id=\"loop-container\"]/div/article/div[1]/h1")).getText();
		
		System.out.println("Message : " + message);
		
		driver.findElement(By.xpath("//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")).click();
		
	}

}
