package seleniumfeatures;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

import java.time.Duration;

public class SeleniumAlerts {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.firefoxdriver().clearDriverCache().setup();
        WebDriver driver = new FirefoxDriver();
        driver.get("https://demoqa.com/alerts");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 300)"); // scroll down 500px

        //confirmation alert
        driver.findElement(By.id("confirmButton")).click();

        Thread.sleep(200);
        Alert confirmationAlert = driver.switchTo().alert();

        confirmationAlert.accept();  //dismiss
        Thread.sleep(500);

        //not neccessary
//        JavascriptExecutor js1 = (JavascriptExecutor) driver;
//        js1.executeScript("window.scrollBy(0, 300)"); // scroll down 500px

        String actualConfirmResult = driver.findElement(By.id("confirmResult")).getText();

        String expectedConfirmationResult = "You selected Ok";

        Thread.sleep(200);

        Assert.assertEquals(actualConfirmResult,expectedConfirmationResult);
        Thread.sleep(200);

        driver.quit();
//      System.out.printf(String.valueOf(Boolean.parseBoolean(confirmResult)));
    }
}
