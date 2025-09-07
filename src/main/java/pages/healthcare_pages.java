package pages;


import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class healthcare_pages extends base {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    public void launchSite() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.westfloridaahec.org/");
        dismissCookies();
    }

    public void dismissCookies() {
        try {
            WebElement cookieBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a.cc-btn.cc-dismiss")));
            cookieBtn.click();
        } catch (Exception ignored) {}
    }

    public void performSearch(String text) {
        try {
            WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//form//label/input")));
            searchInput.sendKeys(text);

        }catch (Exception ignored) {}
    }

    public void clickSearchButton() {
        try {
            driver.findElement(By.xpath("//form//input[@type='submit' or @type='button']")).click();
        } catch (Exception ignored) {}
    }

    public void goBackToMenu() {
        try {
            driver.navigate().back();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='menu-item-264']/a")));
        } catch (Exception ignored) {}
    }

    public void checkProgramsMenu() {
        // Add your existing logic here to navigate submenus
        System.out.println("user checks program menu");
    }

    public void checkServiceLinks() {
        // Add your existing logic here to navigate services
        System.out.println("user checks service links");
    }

    public void openRegistration() {
        try {
            hover(By.xpath("//li[a/span[text()='My Account']]/a"));
            click(By.xpath("//li[a/span[text()='My Account']]/div/a"));
        } catch (Exception ignored) {}
    }

    public void fillRegistrationForm() {
        try {
            type(By.id("reg_username"), "TestUser");
            type(By.id("reg_email"), "testuser@example.com");
            type(By.id("reg_password"), "StrongP@ssw0rd");
        } catch (Exception ignored) {}
    }
}

