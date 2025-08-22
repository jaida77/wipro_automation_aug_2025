//package paralleltest;
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.firefox.FirefoxOptions;
//import org.testng.annotations.Test;
// 
//public class ParallelTest {
//	WebDriver driver;
//	@Test(priority = 1)
//	public void testChrome(){
//		System.out.println("thread ID : " + Thread.currentThread().getId());
//		driver = new ChromeDriver();
//        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
// 
//        driver.getTitle();
// 
//        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500));
// 
//        WebElement textBox = driver.findElement(By.name("my-text"));
//        WebElement submitButton = driver.findElement(By.cssSelector("button"));
// 
//        textBox.sendKeys("Selenium");
//        submitButton.click();
// 
//        WebElement message = driver.findElement(By.id("message"));
//        message.getText();
// 
//        driver.quit();
//	}
//	@Test(priority = 2)
//	public void testfirefox(){
//		System.out.println("thread ID : " + Thread.currentThread().getId());
//		System.setProperty("webdriver.gecko.driver", "C:\\Users\\Lenovo\\Desktop\\WebDriver\\geckodriver.exe");
//		FirefoxOptions options = new FirefoxOptions();
//	    options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe"); // path to Firefox
//	    
//	    driver = new FirefoxDriver(options);
//		WebDriver driver = new FirefoxDriver();
//		try {
//			driver.get("https://www.google.com");
//			driver.manage().window().maximize();
//			String pageTitle = driver.getTitle();
//			System.out.println("Page Title after search: " + pageTitle);
//		}catch(Exception ex) {
//			ex.printStackTrace();
//		}finally {
//			driver.quit();
//		}
//	}
//}

package paralleltest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.Test;

public class ParallelTest {
    WebDriver driver;

    @Test(priority = 1)
    public void testChrome() {
        System.out.println("Chrome thread ID : " + Thread.currentThread().getId());
        
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Lenovo\\Desktop\\WebDriver\\chromedriver.exe");
        driver = new ChromeDriver();
        
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        WebElement textBox = driver.findElement(By.name("my-text"));
        WebElement submitButton = driver.findElement(By.cssSelector("button"));

        textBox.sendKeys("Selenium");
        submitButton.click();

        WebElement message = driver.findElement(By.id("message"));
        System.out.println("Message: " + message.getText());

        driver.quit();
    }

    @Test(priority = 2)
    public void testFirefox() {
        System.out.println("Firefox thread ID : " + Thread.currentThread().getId());

        System.setProperty("webdriver.gecko.driver", "C:\\Users\\Lenovo\\Desktop\\WebDriver\\geckodriver.exe");

        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe"); // path to Firefox
        
        driver = new FirefoxDriver(options);

        driver.get("https://www.google.com");
        driver.manage().window().maximize();

        String pageTitle = driver.getTitle();
        System.out.println("Page Title: " + pageTitle);

        driver.quit();
    }
}

