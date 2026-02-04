package seleniumfeatures;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExceptionHandle {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.firefoxdriver().clearDriverCache().setup();
        WebDriver driver = new FirefoxDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));



        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        //driver.findElement(By.cssSelector("button.orangehrm-login-button")).click();

        /*WebDriverWait waitLogin = new WebDriverWait(driver,Duration.ofSeconds(5));
        waitLogin.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.orangehrm-login-button")));
        driver.findElement(By.cssSelector("button.orangehrm-login-button")).click();*/


        //driver.findElement(By.xpath("//button[@type='submit']"));
    }
}
