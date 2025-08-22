package tasks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class task2_3 {
    public static void main(String[] args) {
        try {
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\Lenovo\\Desktop\\WebDriver\\chromedriver.exe");

            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();

            // Navigate to W3Schools Forms page
            driver.get("https://www.w3schools.com/html/html_forms.asp");

            // Fill first name
            WebElement firstName = driver.findElement(By.name("fname"));
            firstName.clear();
            firstName.sendKeys("John");

            // Fill last name
            WebElement lastName = driver.findElement(By.name("lname"));
            lastName.clear();
            lastName.sendKeys("Doe");

            // Click submit button (opens new tab)
            WebElement submitButton = driver.findElement(By.xpath("//input[@type='submit']"));
            submitButton.click();

            // Switch to new tab
            String originalWindow = driver.getWindowHandle();
            Set<String> allWindows = driver.getWindowHandles();
            for (String window : allWindows) {
                if (!window.equals(originalWindow)) {
                    driver.switchTo().window(window);
                    break;
                }
            }

            // Validate entered data on new page
            String pageSource = driver.getPageSource();
            if (pageSource.contains("John") && pageSource.contains("Doe")) {
                System.out.println("✅ Test Passed! Entered data is displayed on new page.");
            } else {
                System.out.println("❌ Test Failed! Data not displayed.");
            }

            driver.quit();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
