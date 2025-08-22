package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class HomeTest {

    WebDriver driver;

    @BeforeTest
    public void setup() throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Lenovo\\Desktop\\WebDriver\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");

        // Login first to reach home page
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button.radius")).click();

        Thread.sleep(2000); // Wait for page to load
    }

    @Test
    public void homePageTest() {
        // Check if logout button is visible on home page
        WebElement logoutBtn = driver.findElement(By.cssSelector("a.button.secondary.radius"));
        if(logoutBtn.isDisplayed()) {
            System.out.println("Home Page Loaded Successfully. Logout button is visible.");
        } else {
            System.out.println("Home Page not loaded properly");
        }
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }
}
