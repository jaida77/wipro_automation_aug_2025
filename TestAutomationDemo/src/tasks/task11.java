package tasks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class task11 {
    public static void main(String[] args) {
        // Path to chromedriver
        System.setProperty("webdriver.chrome.driver", 
                "C:\\Users\\Lenovo\\Desktop\\WebDriver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        // Launch Chrome
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open OrangeHRM Demo site
        driver.get("https://opensource-demo.orangehrmlive.com/");

        // Create WebDriverWait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Enter Username
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("username"))
        );
        username.sendKeys("Admin");

        // Enter Password
        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("password"))
        );
        password.sendKeys("admin123");

        // Click Login Button (using class name)
        WebElement loginBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.className("orangehrm-login-button"))
        );
        loginBtn.click();

    }
}

