package seleniumGrid;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;


public class AmazonTest extends BaseTest {

    @Test
    public void searchProduct() {

        driver.get("https://www.amazon.in");

        driver.findElement(By.id("twotabsearchtextbox"))
              .sendKeys("Laptop");

        driver.findElement(By.id("nav-search-submit-button"))
              .click();

        String title = driver.getTitle();

        Assert.assertTrue(title.contains("Laptop"));
    }
}