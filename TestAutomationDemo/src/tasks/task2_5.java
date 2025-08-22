package tasks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class task2_5 {
    public static void main(String[] args) {
        // Set up ChromeDriver
        WebDriver driver = new ChromeDriver();

        try {
            // Open test site
            driver.get("https://the-internet.herokuapp.com/checkboxes");
            driver.manage().window().maximize();

            // Locate the first checkbox
            WebElement checkbox1 = driver.findElement(By.xpath("//form[@id='checkboxes']/input[1]"));

            // Check if checkbox is already selected
            if (!checkbox1.isSelected()) {
                checkbox1.click();
            }

            // Validate using isSelected()
            if (checkbox1.isSelected()) {
                System.out.println("✅ Checkbox 1 is selected");
            } else {
                System.out.println("❌ Checkbox 1 is NOT selected");
            }

        } finally {
            // Close browser
            driver.quit();
        }
    }
}
