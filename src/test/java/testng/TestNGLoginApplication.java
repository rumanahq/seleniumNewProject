package testng;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestNGLoginApplication extends BaseClass {

    /*
    1. open a browser
    2.open url
    3.Enter username
    4.Enter password
    5.Click on login button
    6.check page title after login
     */
    //WebDriver driver = new FirefoxDriver();

    WebElement userEle;
    WebElement passEle;


    @BeforeMethod
    public void setup() {
        //open browser
        WebDriverManager.firefoxdriver().clearDriverCache().setup();
        driver = new FirefoxDriver();

        //open login page
        driver.get(applicationUrl);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
    }

    @Test(enabled = false)
    public void loginApplication() {
        userEle = driver.findElement(By.name("username"));
        passEle = driver.findElement(By.name("password"));
        //enter username
        userEle.clear();
        userEle.sendKeys("Admin");

        //enter password
        passEle.clear();
        passEle.sendKeys("admin123");

        //click on login button
        // driver.findElement(By.cssSelector("button.orangehrm-login-button")).click();
        driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
    }

    @Test(enabled = true)
    public void verifyLoginPageTitle() {

        //enter username
        driver.findElement(By.name("username")).clear();
        driver.findElement(By.name("username")).sendKeys("Admin");

        //enter password
        driver.findElement(By.name("password")).clear();
        driver.findElement(By.name("password")).sendKeys("admin123");

        //click on login button

        WebElement eleBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        clickBtn(eleBtn);

//        String actualPageTitle = driver.getTitle();
//        System.out.printf(actualPageTitle);

        String expectedPageTitle = "OrangeHRM";

        //Assertion

//        Assert.assertEquals(actualPageTitle, expectedPageTitle);

//        Assert.assertTrue(actualPageTitle.contains(expectedPageTitle), "Page title does not contain expected text");

        Assert.assertTrue(getPageTitle().contains(expectedPageTitle));

        // Thread.sleep(5);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    @Override
    public String getPageTitle() {
        return driver.getTitle();
    }
}
