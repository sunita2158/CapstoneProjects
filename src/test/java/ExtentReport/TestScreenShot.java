package ExtentReport;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestScreenShot {
	
	WebDriver driver;
	
	@BeforeTest()	
	public void OpenChromeBrowser()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	
	@AfterTest
	public void CloseChromeBrowser() {
		driver.quit();
		
	}
	@Test (priority = 1)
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
	
	@Test (priority = 2)
	public void LogInWithInvalidData()
	{
		//Validate Login 
		//Send User name to User name field 
	
		driver.findElement(By.id("username")).sendKeys("student");
		
		//Send Password to password field 
		driver.findElement(By.id("password")).sendKeys("1Password123");
		
		//Click submit button
		driver.findElement(By.id("submit")).click();
		//Capture the screenshot
		captureScreenShot("ScreenShot_Invalid_Data");
		
		String message =  driver.findElement(By.xpath("//*[@id=\"loop-container\"]/div/article/div[1]/h1")).getText();
		
		System.out.println("Message : " + message);
		
		driver.findElement(By.xpath("//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")).click();
		
		
		
	}
	
	
	public void captureScreenShot(String testname) {

		String fileDestination = System.getProperty("user.dir") + "/screenshot/" + testname + ".png";
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);

		File des = new File(fileDestination);
		try {
			FileHandler.copy(source, des);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
}
