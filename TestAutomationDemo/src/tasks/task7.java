package tasks;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class task7 {
    public static void main(String[] args) {
        // Optional: make Selenium look less like a bot
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("start-maximized");
        WebDriver driver = new ChromeDriver(options);

        try {
            driver.get("https://www.google.com");

            // Locate search box and type query
            WebElement searchBox = driver.findElement(By.name("q"));
            searchBox.sendKeys("Selenium WebDriver");
            searchBox.sendKeys(Keys.ENTER);

            // Wait until result-stats element is visible
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement resultStats = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("result-stats"))
            );

            // Print the number of results
            System.out.println("Search Results: " + resultStats.getText());

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
//            driver.quit();
        }
    }
}
