package tasks;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class task2_11 {
    public static void main(String[] args) {
        // Set path to chromedriver if not in PATH
        // System.setProperty("webdriver.chrome.driver", "chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");

            // Locate dropdown
            WebElement countryDropdown = driver.findElement(By.tagName("select"));
            Select select = new Select(countryDropdown);

            // ✅ Select by Index (5th option -> index starts at 0)
            select.selectByIndex(4); 
            String selectedTextByIndex = select.getFirstSelectedOption().getText();
            System.out.println("Selected by index (4): " + selectedTextByIndex);

            if (selectedTextByIndex.equals("Angola")) {
                System.out.println("✅ Validation Passed: Correct option selected by index");
            } else {
                System.out.println("❌ Validation Failed: Expected 'Angola', but got " + selectedTextByIndex);
            }

            // ✅ Select by Value (USA)
            select.selectByValue("USA"); 
            String selectedTextByValue = select.getFirstSelectedOption().getText();
            System.out.println("Selected by value (USA): " + selectedTextByValue);

            if (selectedTextByValue.equals("United States of America")) {
                System.out.println("✅ Validation Passed: Correct option selected by value");
            } else {
                System.out.println("❌ Validation Failed: Expected 'United States of America', but got " + selectedTextByValue);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
