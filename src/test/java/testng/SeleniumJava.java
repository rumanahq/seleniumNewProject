package testng;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class SeleniumJava {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.firefoxdriver().clearDriverCache().setup();
        WebDriver driver = new FirefoxDriver();

        driver.get("https://opensource-demo.orangehrmlive.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.findElement(By.name("username")).sendKeys("Admin");
        Thread.sleep(5);

        driver.findElement(By.name("password")).sendKeys("admin123");
        Thread.sleep(3);
        //driver.findElement(By.cssSelector("button.orangehrm-login-button")).click();
        driver.findElement(By.xpath("//button[@type='submit']"));
        Thread.sleep(5);

       // Assert.assertTrue(Boolean.parseBoolean(driver.getTitle()));

    }
}


