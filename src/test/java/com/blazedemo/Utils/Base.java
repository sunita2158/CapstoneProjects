package com.blazedemo.Utils;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class Base {
	
	public WebDriver driver;
	@BeforeTest(alwaysRun = true)
	public void setUp() {
		System.out.println("Before");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://blazedemo.com/");
	}

	@AfterTest(alwaysRun = true)
	public void tearDown() {
		System.out.println("After");
		driver.quit();

	}
	
	public static void getScreenshot(WebDriver driver, String fileName) 
	{
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		File temp = ts.getScreenshotAs(OutputType.FILE);
		//File dest = new File(System.getProperty("user.dir")+"//Screenshots//Test"+System.currentTimeMillis()+".png");
		File dest = new File(System.getProperty("user.dir")+"//Screenshots//" + fileName+".png");
		
		try {
			FileHandler.copy(temp,dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
}
