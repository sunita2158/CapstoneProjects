package stepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class practiceTestAutomation {

	WebDriver driver;

	@Given("The user launch application URL {string}")
	public void the_user_launch_application_url(String string) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(string);
	}

	@When("The user enter the User name {string}")
	public void the_user_enter_the_user_name(String string) {
		System.out.println("User name is : " + string  );
		driver.findElement(By.id("username")).sendKeys(string);
	}

	@When("The user enter the Password {string}")
	public void the_user_enter_the_password(String string) {
		System.out.println("Password is :  " + string);
		driver.findElement(By.id("password")).sendKeys(string);
	}

	@When("The user submit login page")
	public void the_user_submit_login_page() {
		driver.findElement(By.id("submit")).click();;
	}

	@Then("The user validates the login Successfully")
	public void the_user_validates_the_login_successfully() {
	String logInMessage = driver.findElement(By.className("post-title")).getText();
	System.out.println(logInMessage);
	driver.close();
	}

}
