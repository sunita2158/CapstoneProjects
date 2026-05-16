package stepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GoogleLinkSteps {
	
	WebDriver driver;
	
	@Before
	public void setupBrowser() {
		 driver = new ChromeDriver();
	}
	
	@Given("I open Google page {string}")
	public void i_open_google_page(String string) {
	   
	    driver.manage().window().maximize();
	    driver.get(string);
	}

	@When("I click Gmail")
	public void i_click_gmail() {
	    driver.findElement(By.linkText("Gmail")).click();
	}

	@Then("I validate Gmail page")
	public void i_validate_gmail_page() {
	  System.out.println("Gnmail Title ---->  "+driver.getTitle());
	}

	@When("I click on Images")
	public void i_click_on_images() {
	  driver.findElement(By.linkText("Images")).click();
	}

	@Then("I validate Image Page")
	public void i_validate_image_page() {
	   System.out.println("Images Title -----> " + driver.getTitle());
	}


	@When("I click on adver")
	public void i_click_on_adver() {
	   driver.findElement(By.partialLinkText("Adver")).click();
	}

	@Then("I validate adv Page")
	public void i_validate_adv_page() {
	    System.out.println("Advertising page Title ------->  " + driver.getTitle());
	}
	
	@When("I close browser")
	public void i_close_browser() {
	    driver.quit();
	}

}
