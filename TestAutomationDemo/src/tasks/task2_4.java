package tasks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class task2_4 {
    public static void main(String[] args) {
        // Setup ChromeDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open W3Schools form page
        driver.get("https://www.w3schools.com/html/html_forms.asp");

        // Locate First Name field
        WebElement firstName = driver.findElement(By.id("fname"));
        firstName.clear();   // clear existing value
        firstName.sendKeys("John");

        // Locate Last Name field
        WebElement lastName = driver.findElement(By.id("lname"));
        lastName.clear();   // clear existing value
        lastName.sendKeys("Doe");

        // Click Submit button
        driver.findElement(By.xpath("//input[@type='submit']")).click();

        // Validate by checking page source
        String pageSource = driver.getPageSource();
        if (pageSource.contains("John") && pageSource.contains("Doe")) {
            System.out.println("✅ Correct value submitted");
        } else {
            System.out.println("❌ Incorrect value submitted");
        }

        driver.quit();
    }
}

