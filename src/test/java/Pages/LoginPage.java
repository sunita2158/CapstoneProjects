package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import Utils.WebDriverFactory;

public class LoginPage extends WebDriverFactory {

	public LoginPage(WebDriver driver) {
		super(driver);

	}

	final By signIn = By.xpath("//*[@id='signin']");

	final By userName = By.xpath("//*[@id=\"username\"]/div/div[2]");
	final By selectUserName = By.xpath("//*[@id=\"react-select-2-option-0-0\"]");
	final By password = By.xpath("//*[@id=\"password\"]/div/div[2]/div");
	final By selectPassword = By.xpath("//*[@id=\"react-select-3-option-0-0\"]");
	final By loginButton = By.id("login-btn");
	final By logOut = By.xpath("//*[@id=\"signin\"]");
	final By errorMessage = By.xpath("//*[@id=\"__next\"]/div[2]/div/form/div[2]/h3");

	final By invaldPass = By.id("password");

	public void clickSignIn() {
		click(signIn);
		System.out.println("Current Url of Home page is : " + getCurrentURL());
	}

	public void logIn() {
		System.out.println("Current Url in Login page is : " + getCurrentURL());
		click(userName);
		click(selectUserName);
		click(password);
		click(selectPassword);

		click(loginButton);

		Assert.assertTrue(isElementDisplayed(logOut), "Logout not displayed");
		System.out.println("Logout displayed !!");

	}

	public void loginInvalidCredentials() {
		// Select valid username
		click(userName);
		click(selectUserName);
		// Insert invalid password
		invalidPassword(invaldPass);
		click(loginButton);
		String errMsg = getElement(errorMessage);
		Assert.assertEquals(errMsg, "Invalid Password", "Error message not displayed !!");
	}

	public void loginWithEmptyPassword() {
		// Select Username
		click(userName);
		click(selectUserName);

		// Click Login button without entering valid password
		click(loginButton);
		Assert.assertEquals(getElement(errorMessage), "Invalid Password", "Error message not displayed !!");

	}

}
