package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public abstract class BaseClass {

    WebDriver driver;
    public String userName = "Admin";
    public String passWord = "admin123";
    // public String getPageTitle();

    public abstract String getPageTitle();

    public String applicationUrl = "https://opensource-demo.orangehrmlive.com/";

    public void clickBtn(WebElement elementBtn) {
        elementBtn.click();
    }

}
