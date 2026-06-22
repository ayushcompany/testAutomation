package seleniumm;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class actiondemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // 🔥 WAIT + FIND ELEMENT (THIS IS THE FIX)
        WebElement accountList = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("nav-link-accountList"))
        );

        Actions actions = new Actions(driver);
        actions.moveToElement(accountList).perform();
        
        actions.moveToElement(driver.findElement(By.id("nav-search-bar-form"))).click().keyDown(Keys.SHIFT).sendKeys("hello").build().perform();
    }
}