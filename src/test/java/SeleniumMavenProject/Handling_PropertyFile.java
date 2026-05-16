package SeleniumMavenProject;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import SeleniumProject.baseFunction;

public class Handling_PropertyFile extends baseFunction{
	
	String filename ="E:\\Sunita\\StarAgile\\StudyMaterial_ManualTesting\\Phase_1\\"
			+ "Web_Driver\\Sunita_SeleniumWorkspace\\SeleniumMavenProject\\src\\test\\resources\\testconfigurations.properties";
	Properties prop;
  @BeforeTest
  public void setupPropFile() throws IOException {
	  
	  File file = new File(filename);
	  FileInputStream fis = new FileInputStream(file);
	  prop = new Properties();
	  prop.load(fis);
	  
  }
  @Test
  public void testA() {
	  
	  System.out.println("browserName  : "+ prop.getProperty("browserName"));
  }
  
  @Test
   public void loginScenario() {
	  //User Property File for required data
	  launchBrowser(prop.getProperty("browserName"));
	  	launchURL(prop.getProperty("appURL"));	
	  
	  		//Validate Login 
			//Send User name to User name field 
			driver.findElement(By.id(prop.getProperty("username_id"))).sendKeys(prop.getProperty("Validusername"));
			
			//Send Password to password field 
			driver.findElement(By.id(prop.getProperty("password_id"))).sendKeys(prop.getProperty("Validpassword"));
			
			//Click submit button
			driver.findElement(By.id(prop.getProperty("loginButton_id"))).click();
			
			String message =  driver.findElement(By.xpath("//*[@id=\"loop-container\"]/div/article/div[1]/h1")).getText();
			
			System.out.println("Message : " + message);
			
			driver.findElement(By.xpath("//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")).click();

			quitBrowser();
  }
  
}
