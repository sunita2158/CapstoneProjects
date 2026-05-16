package seleniumGrid;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class BaseTest {
	protected WebDriver driver;
	@Parameters({"browser"})
  @BeforeMethod
  public void crossBrowserTest(String browser) throws MalformedURLException {
	  if(browser.equalsIgnoreCase("Chrome"))
	  {
		  ChromeOptions options = new ChromeOptions();
		  driver = new RemoteWebDriver(new URL("http://localhost:4444"),options);
		  System.out.println("Session creted on Chrome !");
	  }
	  else if(browser.equalsIgnoreCase("firefox"))
	  {
		  FirefoxOptions options = new FirefoxOptions();
		  driver = new RemoteWebDriver(new URL("http://localhost:4444"),options);
		  System.out.println("Session creted on Firefox !");
	  }
	  else if(browser.equalsIgnoreCase("edge"))
	  {
		  EdgeOptions options = new EdgeOptions();
		  driver = new RemoteWebDriver(new URL("http://localhost:4444"),options);
		  System.out.println("Session creted on Edge !");
	  }
	  
	 
  }
	@AfterMethod
	public void tearDown() 
	{
		driver.quit();
	}
}
