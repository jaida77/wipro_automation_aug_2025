package tasks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class task2_1 {
    public static void main(String[] args) {
        try {
            // Set path to your downloaded chromedriver.exe
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\Lenovo\\Desktop\\WebDriver\\chromedriver.exe");

            // Launch Chrome
            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();

            // Navigate to OrangeHRM demo site
            driver.get("https://opensource-demo.orangehrmlive.com/");

            // Explicit wait
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Enter username
            WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
            username.sendKeys("Admin");

            // Enter password
            WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
            password.sendKeys("admin123");

            // Click login
            WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
            loginButton.click();

            // Validate title
            String expectedTitle = "OrangeHRM";
            String actualTitle = driver.getTitle();

            if (expectedTitle.equals(actualTitle)) {
                System.out.println("Login Successful! Title matched: " + actualTitle);
            } else {
                System.out.println("Login Failed! Expected: " + expectedTitle + ", but got: " + actualTitle);
            }

            driver.quit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

