package Utils;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;


public class WebDriverFactory {

	WebDriver driver;
	WaitUtils wait;

	public WebDriverFactory(WebDriver driver) {
		this.driver = driver;
		wait = new WaitUtils(driver);
	}

	public void click(By locators) {
		wait.waitForClickable(locators).click();
	}

	public void type(By locators, String text) {
		wait.waitForVisibility(locators).sendKeys(text);
	}

	public String getCurrentURL() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver.getCurrentUrl();
	}

	public boolean isElementDisplayed(By locator) {
		return wait.waitForVisibility(locator).isDisplayed();

	}

	public void invalidPassword(By locator) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("document.getElementById('password').value='invalidPassword';");
		System.out.println("Invalid password entered");
	}

	public String getElement(By locator) {
		return wait.waitForVisibility(locator).getText();

	}

}
