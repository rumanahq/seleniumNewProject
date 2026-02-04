package seleniumfeatures;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;
import java.util.List;

public class SeleniumCsscelcetor {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.firefoxdriver().clearDriverCache().setup();
        WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();

        //Drag and drop  done
//        driver.get("https://demoqa.com/droppable/");
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        WebElement draggable  = driver.findElement(By.id("draggable"));
//        WebElement droppable = driver.findElement(By.id("droppable"));
//        Actions actions = new Actions(driver);
//        actions.dragAndDrop(draggable,droppable).build().perform();



        //cssCelector done
       /*driver.get("https://opensource-demo.orangehrmlive.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        String text = driver.findElement(By.cssSelector("h5[class^=\"oxd-text\"]")).getText();
        System.out.println(text);*/

        //Find of webElements done
        driver.get("https://demoqa.com/links");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 300)"); // scroll down 500px

        //done
//        List<WebElement> elements = driver.findElements(By.tagName("a"));
//        System.out.println("Total links:" + elements.size());
//        for (int i=0; i<elements.size(); i++){
//            System.out.println("Links:" + " " + elements.get(i).getText());
//        }

        List<WebElement> elements = driver.findElements(By.tagName("a"));
        System.out.println("Total Links:" + elements.size());
        for(WebElement element : elements){
            System.out.println("Links:" + "" +element.getText() );
        }


        driver.quit();
    }
}
