package seleniumfeatures;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;


public class RadioButtonSelect {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.firefoxdriver().clearDriverCache().setup();
        WebDriver driver = new FirefoxDriver();

       /* driver.get("https://demo.guru99.com/test/radio.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.findElement(By.id("vfb-7-2")).click();
        driver.findElement(By.id("vfb-6-0")).click();
        Thread.sleep(20);*/


        //driver.quit();

       // boolean selected = driver.findElement(By.id("vfb-7-2")).isSelected();
       // System.out.println("Checkbox is selected :?" + selected);
       // Thread.sleep(10);

        // Drop down list

        driver.get("https://formstone.dev/components/dropdown/demo/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

         WebElement element =  driver.findElement(By.id("demo_basic"));
        Select select = new Select(element);
        select.selectByVisibleText("Two");


    }
}
