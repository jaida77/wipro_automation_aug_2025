package tasks;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class task2_12 {
    public static void main(String[] args) throws InterruptedException {
        // Set path to chromedriver if not in PATH
      

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open the page
        driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");

        // Locate the dropdown
        WebElement dropdownElement = driver.findElement(By.tagName("select"));

        // Create Select object
        Select dropdown = new Select(dropdownElement);

        // Get all options
        List<WebElement> allOptions = dropdown.getOptions();

        System.out.println("Dropdown contains " + allOptions.size() + " countries:");

        // Print each option text
        for (WebElement option : allOptions) {
            System.out.println(option.getText());
        }

        // Close browser
        driver.quit();
    }
}
