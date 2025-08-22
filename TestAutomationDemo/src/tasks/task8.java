package tasks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class task8 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            driver.get("https://opensource-demo.orangehrmlive.com/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Wait for username and password fields
            WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("username"))
            );
            WebElement password = driver.findElement(By.name("password"));
            WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));

            // Login
            username.sendKeys("Admin");
            password.sendKeys("admin123");
            loginBtn.click();

            // Wait until Dashboard is visible (safer than just title)
            wait.until(ExpectedConditions.titleIs("OrangeHRM"));

            String actualTitle = driver.getTitle();
            if (actualTitle.equals("OrangeHRM")) {
                System.out.println("✅ Title Validation Passed: " + actualTitle);
            } else {
                System.out.println("❌ Title Validation Failed. Got: " + actualTitle);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
