package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginTest {

    WebDriver driver;

    @BeforeTest
    public void setup() {
        // Set path to your chromedriver
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Lenovo\\Desktop\\WebDriver\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");
    }

    @Test
    public void loginTest() throws InterruptedException {
        // Locate username, password and login button
        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginBtn = driver.findElement(By.cssSelector("button.radius"));

        // Enter credentials
        username.sendKeys("tomsmith");
        password.sendKeys("SuperSecretPassword!");
        loginBtn.click();

        Thread.sleep(2000); // Wait for page to load

        // Verify login success
        WebElement successMsg = driver.findElement(By.id("flash"));
        if(successMsg.isDisplayed()) {
            System.out.println("Login Successful: " + successMsg.getText());
        } else {
            System.out.println("Login Failed");
        }
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }
}
