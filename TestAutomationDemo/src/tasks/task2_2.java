package tasks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class task2_2 {
    public static void main(String[] args) {
        try {
            // Set path to your downloaded chromedriver.exe
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\Lenovo\\Desktop\\WebDriver\\chromedriver.exe");

            // Launch Chrome
            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();

            // Navigate to Google
            driver.get("https://www.google.com");

            // Accept cookies or handle consent (if shown in your region)
            try {
                WebElement agreeBtn = driver.findElement(By.xpath("//div[contains(text(),'I agree') or contains(text(),'Accept all')]"));
                agreeBtn.click();
                Thread.sleep(2000); // wait after clicking
            } catch (Exception ignored) {
                // No consent popup appeared
            }

            // Locate search box and enter text
            WebElement searchBox = driver.findElement(By.name("q"));
            searchBox.sendKeys("Selenium WebDriver");

            // Click on Google Search button
            WebElement searchButton = driver.findElement(By.name("btnK"));
            searchButton.click();

            // Wait for results
            Thread.sleep(3000);

            // Validate: page contains "Selenium"
            String pageSource = driver.getPageSource();
            if (pageSource.contains("Selenium")) {
                System.out.println("✅ Test Passed! 'Selenium' found in results.");
            } else {
                System.out.println("❌ Test Failed! 'Selenium' not found in results.");
            }

            // Close browser
            driver.quit();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
