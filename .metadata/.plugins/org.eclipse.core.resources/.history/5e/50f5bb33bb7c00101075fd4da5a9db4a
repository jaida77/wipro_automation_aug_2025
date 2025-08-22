package tasks;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class task10 {
    public static void main(String[] args) throws InterruptedException {
        // Set up ChromeDriver
        WebDriver driver = new ChromeDriver();

        // Open OrangeHRM login page
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Maximize window
        driver.manage().window().maximize();

        // Wait for page to load
        Thread.sleep(2000);

        // Locate username field by name
        WebElement username = driver.findElement(By.name("username"));
        username.sendKeys("Admin");

        // Locate password field by name
        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys("admin123");

        // Locate login button by class name and click
        WebElement loginBtn = driver.findElement(By.className("orangehrm-login-button"));
        loginBtn.click();

        // Wait to observe result
        Thread.sleep(3000);

        // Close browser
        driver.quit();
    }
}
