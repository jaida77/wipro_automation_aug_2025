package tasks;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class task12 {
    public static void main(String[] args) {
        // Set path to chromedriver
        System.setProperty("webdriver.chrome.driver", 
                "C:\\Users\\Lenovo\\Desktop\\WebDriver\\chromedriver.exe");

        // Launch Chrome
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open OrangeHRM Demo site
        driver.get("https://opensource-demo.orangehrmlive.com/");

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

        // Click Login Button
        WebElement loginBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("button.orangehrm-login-button"))
        );
        loginBtn.click();

        // ✅ Wait until dashboard is loaded (any element unique to dashboard)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("oxd-topbar-header")));

        // Now find all hyperlinks by <a> tag
        List<WebElement> links = driver.findElements(By.tagName("a"));

        // Print total and each link text + URL
        System.out.println("Total hyperlinks: " + links.size());
        for (WebElement link : links) {
            System.out.println("Link Text: " + link.getText() + " | URL: " + link.getAttribute("href"));
        }


    }
}

