package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GoogleTitleSteps {
	
	@Given("The user launch Google URL")
	public void userLaunchGoogleURL()
	{
		System.out.println("Google launched..!!");
	}

	@When("The user reads the page title")
	public void userReadPageTitle() {
		System.out.println("User reads the Google title...!!");
	}
	
	@Then("The user validates the page title")
	public void userValidatesTitle() {
		System.out.println("Validate the page..!!");
	}
}
