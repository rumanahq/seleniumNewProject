package seleniumfeatures;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class SeleniumPromptAlert {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.firefoxdriver().clearDriverCache().setup();
        WebDriver driver = new FirefoxDriver();
        driver.get("https://demoqa.com/alerts");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 300)"); // scroll down 500px

        // prompt alert
        driver.findElement(By.id("promtButton")).click();
        Thread.sleep(200);
        driver.switchTo().alert().sendKeys("SQL learning Academy");
        Thread.sleep(700);
        driver.switchTo().alert().accept();
        Thread.sleep(500);

        driver.quit();
    }
}