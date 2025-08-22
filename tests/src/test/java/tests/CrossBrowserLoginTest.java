package tests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CrossBrowserLoginTest {

    WebDriver driver;
    
    @BeforeClass
    public void runOnBothBrowsers() {

        System.out.println("Launching Chrome...");
        driver = new ChromeDriver();
        runTests();
        driver.quit();


        System.out.println("Launching Firefox...");
        System.setProperty("webdriver.gecko.driver", "C:\\Users\\Lenovo\\Desktop\\WebDriver\\geckodriver.exe");
        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("C:/Program Files/Mozilla Firefox/firefox.exe");
        driver = new FirefoxDriver(options);
        runTests();
        driver.quit();
    }


    public void runTests() {
        driver.manage().window().maximize();
        verifySomething();
        openGoogle();
    }

    @Test
    public void verifySomething() {
        System.out.println("Task is running!");
    }

    @Test
    public void openGoogle() {
        driver.get("https://google.com");
        System.out.println("Browser title is: " + driver.getTitle());
    }

    @AfterClass
    public void cleanUp() {
        if (driver != null) {
            driver.quit();
        }
    }
}

