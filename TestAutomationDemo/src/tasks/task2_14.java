package tasks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class task2_14 {
    public static void main(String[] args) throws InterruptedException {
        // Set ChromeDriver (make sure chromedriver.exe is in your PATH or project folder)

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://demoqa.com/select-menu");

        // Locate multi-select dropdown
        WebElement multiSelect = driver.findElement(By.id("cars"));
        Select select = new Select(multiSelect);

        // Check if dropdown supports multiple selection
        if (select.isMultiple()) {
            // Select multiple values
            select.selectByVisibleText("Volvo");
            select.selectByVisibleText("Saab");
            select.selectByVisibleText("Opel");

            // Print all selected values
            List<WebElement> selectedOptions = select.getAllSelectedOptions();
            System.out.println("Selected options are:");
            for (WebElement option : selectedOptions) {
                System.out.println(option.getText());
            }

            // ✅ Validate selections
            if (selectedOptions.size() == 3) {
                System.out.println("Validation Passed ✅ - All values selected correctly.");
            } else {
                System.out.println("Validation Failed ❌");
            }

            // Deselect one to test
            select.deselectByVisibleText("Saab");
            System.out.println("After deselecting Saab:");
            for (WebElement option : select.getAllSelectedOptions()) {
                System.out.println(option.getText());
            }
        } else {
            System.out.println("This dropdown does not allow multiple selections.");
        }

        Thread.sleep(3000);
        driver.quit();
    }
}
