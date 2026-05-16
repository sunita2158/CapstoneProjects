package Pages;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Utils.ConfigReader;

public class BaseTest {
	protected WebDriver driver;
	protected ExtentSparkReporter htmlReport;
	protected ExtentReports report;
	protected ExtentTest test1;
	
  @BeforeClass(alwaysRun = true)
  public void setUp() throws IOException {
	  System.out.println("Before");
		driver = new ChromeDriver();
		//driver.get("https://bstackdemo.com/");
		driver.get(ConfigReader.getProperties().getProperty("baseURL"));
		driver.manage().window().maximize();
	}
  
  @BeforeClass(alwaysRun = true)
  public void generateExtentReport() {
		//htmlReport = new ExtentSparkReporter("BStackDemoReport"+System.currentTimeMillis()+".html");
	  htmlReport = new ExtentSparkReporter("BStackDemoReport" + System.currentTimeMillis()+".html");

		report = new ExtentReports();
		report.attachReporter(htmlReport);

		// ExtentTest test1;
		// added some environment infor to report.
		report.setSystemInfo("ProjectName", "BStackDemo");
		report.setSystemInfo("Machine", "Windows");
		report.setSystemInfo("Company", "Star Agile");
		report.setSystemInfo("User", "BStack user");
		report.setSystemInfo("Browser", "Chrome");
		report.setSystemInfo("Tool", "Selenium Webdriver");

		// configuration to report
		htmlReport.config().setDocumentTitle("My Automation Extent Report");
		htmlReport.config().setReportName("Selenium Report");
		htmlReport.config().setTheme(Theme.DARK);
		htmlReport.config().setTimeStampFormat("dd-MMMM-YYYY");
	}

	@AfterMethod(alwaysRun = true)
	public void integrateLisnters(ITestResult result) {
		// ITestResult will give you detailed information about the @Test

		if (result.getStatus() == ITestResult.SUCCESS) {
			test1.log(Status.PASS, MarkupHelper.createLabel(result.getName(), ExtentColor.GREEN));
		} else if (result.getStatus() == ITestResult.FAILURE) {
			test1.log(Status.FAIL, MarkupHelper.createLabel(result.getName(), ExtentColor.RED));
			test1.fail(result.getThrowable()); // getThrowable() will get the failure log
			String screenShotPath = captureScreenShot(result.getName());
			test1.addScreenCaptureFromPath(screenShotPath);
		} else if (result.getStatus() == ITestResult.SKIP) {
			test1.log(Status.SKIP, MarkupHelper.createLabel(result.getName(), ExtentColor.ORANGE));
			test1.skip(result.getThrowable());
		}
	}

	public String captureScreenShot(String testname) {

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
		return fileDestination;
	}
	
  	@AfterClass (alwaysRun = true)
	public void tearDown()
	{
		System.out.println("After");
		report.flush();
		driver.quit();
	}
  	
  }

