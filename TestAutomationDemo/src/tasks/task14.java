package tasks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class task14 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\Lenovo\\Desktop\\WebDriver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open OrangeHRM
        driver.get("https://opensource-demo.orangehrmlive.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Login
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("username"))
        );
        username.sendKeys("Admin");

        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("password"))
        );
        password.sendKeys("admin123");

        WebElement loginBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.className("orangehrm-login-button"))
        );
        loginBtn.click();

        // Click Admin menu (Relative XPath)
        WebElement adminMenuRel = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Admin']"))
        );
        adminMenuRel.click();
        System.out.println("Clicked Admin menu using Relative XPath");

        // ✅ Locate the search box using CSS Selector and type "Admin"
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("input[placeholder='Search']")
                )
        );
        searchBox.sendKeys("Admin");
        System.out.println("Typed 'Admin' in the search box");

        driver.quit();
    }
}
