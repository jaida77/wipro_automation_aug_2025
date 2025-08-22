package tests1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTest {

    WebDriver driver;

    // Setup method with browser parameter
    @Parameters("browser")
    @BeforeTest
    public void setup(@Optional("chrome") String browser) {
        if (browser.equalsIgnoreCase("chrome")) {
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\Lenovo\\Desktop\\WebDriver\\chromedriver.exe");
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            System.setProperty("webdriver.gecko.driver", "C:\\Users\\Lenovo\\Desktop\\WebDriver\\geckodriver.exe");
            FirefoxOptions options = new FirefoxOptions();
            options.setBinary("C:/Program Files/Mozilla Firefox/firefox.exe");
            driver = new FirefoxDriver(options);
        }

        driver.manage().window().maximize();
    }

    // Example test
    @Test
    public void verifySomething() {
        System.out.println("Task 11 is running!");
    }

    // Test that uses WebDriver
    @Test
    public void openGoogle() {
        driver.get("https://google.com");
        System.out.println("Browser title is: " + driver.getTitle());
    }

    // Proper teardown
    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

