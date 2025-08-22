package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviders{

    WebDriver driver;

    @BeforeClass
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Lenovo\\Desktop\\WebDriver\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");
    }

    // 1️⃣ DataProvider method
    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][] {
            {"tomsmith", "SuperSecretPassword!"},  // valid credentials
            {"admin", "admin123"},                  // invalid
            {"user", "user123"}                     // invalid
        };
    }

    // 2️⃣ Test method using DataProvider
    @Test(dataProvider = "loginData")
    public void testLogin(String username, String password) throws InterruptedException {
        WebElement userField = driver.findElement(By.id("username"));
        WebElement passField = driver.findElement(By.id("password"));
        WebElement loginBtn = driver.findElement(By.cssSelector("button.radius"));

        // Clear previous input
        userField.clear();
        passField.clear();

        userField.sendKeys(username);
        passField.sendKeys(password);
        loginBtn.click();

        Thread.sleep(2000); // wait for response

        WebElement message = driver.findElement(By.id("flash"));
        if (message.isDisplayed()) {
            System.out.println("Login attempt with [" + username + "/" + password + "] resulted in: " + message.getText());
        }
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
