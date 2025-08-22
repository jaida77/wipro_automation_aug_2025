package tasks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class task2_10 {
    public static void main(String[] args) {
        // Launch Chrome
        WebDriver driver = new ChromeDriver();

        try {
            // Open the test site
            driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
            driver.manage().window().maximize();

            // Locate the dropdown element
            WebElement countryDropdown = driver.findElement(By.xpath("//select"));

            // Use Select class
            Select select = new Select(countryDropdown);

            // Select India by Visible Text
            select.selectByVisibleText("India");

            // Validate: check if the selected option is India
            String selectedOption = select.getFirstSelectedOption().getText();

            if (selectedOption.equals("India")) {
                System.out.println("✅ Correct country selected: " + selectedOption);
            } else {
                System.out.println("❌ Incorrect selection: " + selectedOption);
            }

        } finally {
            // Close browser
            driver.quit();
        }
    }
}
