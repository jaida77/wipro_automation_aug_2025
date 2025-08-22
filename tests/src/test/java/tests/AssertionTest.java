package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AssertionTest {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        // Make sure ChromeDriver is in your PATH or set the property
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testTitleAndSearchBox() {
        driver.get("https://google.com");

        // Assertion 1 - Page title should be "Google"
        Assert.assertEquals(driver.getTitle(), "Google", "Title did not match!");

        // Assertion 2 - Search box should be displayed
        WebElement searchBox = driver.findElement(By.name("q"));
        Assert.assertTrue(searchBox.isDisplayed(), "Search box is not displayed!");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
