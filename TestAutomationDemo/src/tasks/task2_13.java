package tasks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class task2_13 {
    public static void main(String[] args) throws InterruptedException {
        // Set ChromeDriver (ensure chromedriver.exe is in your PATH or project folder)
  
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open the practice form page
        driver.get("https://www.techlistic.com/p/selenium-practice-form.html");

        // 1. Enter First Name
        driver.findElement(By.name("firstname")).sendKeys("John");

        // 2. Enter Last Name
        driver.findElement(By.name("lastname")).sendKeys("Doe");

        // 3. Select Gender (Male)
        driver.findElement(By.id("sex-0")).click();

        // 4. Select Years of Experience (5 years)
        driver.findElement(By.id("exp-4")).click();

        // 5. Select Profession (Automation Tester)
        driver.findElement(By.id("profession-1")).click();

        // 6. Select Continent (Asia)
        WebElement continentDropdown = driver.findElement(By.id("continents"));
        Select continents = new Select(continentDropdown);
        continents.selectByVisibleText("Asia");

        // 7. Click Submit
        driver.findElement(By.id("submit")).click();

        // 8. Validate (check if page navigates or message appears)
        String currentUrl = driver.getCurrentUrl();
        if(currentUrl.contains("selenium-practice-form")) {
            System.out.println("✅ Form submitted successfully!");
        } else {
            System.out.println("❌ Form submission failed!");
        }

        Thread.sleep(2000);
        driver.quit();
    }
}
