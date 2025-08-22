package tasks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class task13 {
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

        // ✅ Absolute XPath for Admin menu
        WebElement adminMenuAbs = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a/span")
                )
        );
        adminMenuAbs.click();
        System.out.println("Clicked Admin menu using Absolute XPath");

        // Go back to dashboard (to show relative XPath works too)
        driver.navigate().back();

        // ✅ Relative XPath for Admin menu
        WebElement adminMenuRel = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[text()='Admin']")
                )
        );
        adminMenuRel.click();
        System.out.println("Clicked Admin menu using Relative XPath");

        driver.quit();
    }
}
