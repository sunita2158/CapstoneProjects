package ExtentReport;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ScreenShot_Assignment {
	
	WebDriver driver;
	ExtentSparkReporter htmlReport;
	ExtentReports report;
	ExtentTest test1;
	
	@BeforeTest()	
	public void OpenChromeBrowser()
	{
		htmlReport = new ExtentSparkReporter("TestScreenShot.html");
		report = new ExtentReports();
		report.attachReporter(htmlReport);
		
		//Set report
		report.setSystemInfo("Project Name", "Automation ScreenshotReport");
		report.setSystemInfo("Machine", "Mac");
		report.setSystemInfo("Company", "Star Agile");
		report.setSystemInfo("User", "Automation user");
		report.setSystemInfo("Browser", "Chrome");
		report.setSystemInfo("Tool", "Selenium Webdriver");
		
		//Configuration
		htmlReport.config().setDocumentTitle("Automation Report");
		htmlReport.config().setReportName("Selimium Report");
		htmlReport.config().setTheme(Theme.DARK);
		htmlReport.config().setTimeStampFormat("dd-MMMM-YYYY");
		
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	
	@AfterTest
	public void CloseChromeBrowser() {
		driver.quit();
		report.flush();
	}
	
	@Test (priority = 1, groups = "smoke")
	public void LogIn()
	{
		//Validate Login 
		//Send User name to User name field 
		
		test1 = report.createTest("Login with valide credentials");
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
		test1 = report.createTest("Login with invalid credentials");
		driver.findElement(By.id("username")).sendKeys("student");
		
		//Send Password to password field 
		driver.findElement(By.id("password")).sendKeys("1Password123");
		
		//Click submit button
		driver.findElement(By.id("submit")).click();
		
		String message =  driver.findElement(By.xpath("//*[@id=\"loop-container\"]/div/article/div[1]/h1")).getText();
		
		System.out.println("Message : " + message);
		
		driver.findElement(By.xpath("//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")).click();
	
	}
	
	public void integrateListners(ITestResult result) {
		// ITestResult will give you detailed information about the @Test
		
		if(result.getStatus() == ITestResult.SUCCESS) {
			test1.log(Status.PASS, MarkupHelper.createLabel(result.getName(), ExtentColor.GREEN));
			}
		else {
			test1.log(Status.FAIL, MarkupHelper.createLabel(result.getName(), ExtentColor.RED));
			test1.fail(result.getThrowable());
			String screanShotPath =  captureScreenshot(result.getName());
			test1.addScreenCaptureFromPath(screanShotPath);
		}
	}

	private String captureScreenshot(String testname) {
		String fileDestination = System.getProperty("user.dir") + "/screenshot" + testname;
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File des =  new File(fileDestination);
		try {
			FileHandler.copy(source,des);
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return fileDestination;
	}
}
