package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

public class base {

    public static WebDriver driver;

    public void click(By locator) {
        driver.findElement(locator).click();
    }

    public void type(By locator, String value) {
        WebElement element = driver.findElement(locator);
        element.clear();
        element.sendKeys(value);
    }

    public void hover(By locator) {
        Actions action = new Actions(driver);
        WebElement element = driver.findElement(locator);
        action.moveToElement(element).perform();
    }
}
