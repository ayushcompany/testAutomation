package seleniumm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
 WebDriver driver = new ChromeDriver();
 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
 driver.get("https://rahulshettyacademy.com/locatorspractice/");
 driver.findElement(By.id("inputUsername")).sendKeys("rahul");
 driver.findElement(By.name("inputPassword")).sendKeys("hello123");
 driver.findElement(By.className("signInBtn")).click();
 System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
 driver.findElement(By.linkText("Forgot your password?")).click();
 Thread.sleep(2000);
 driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("ius");
 driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("ayushsheoran26@gmail.com");
 driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("9812626042");
 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
System.out.println(driver.findElement(By.cssSelector("form p")).getText());
driver.findElement(By.cssSelector("button[class='go-to-login-btn'")).click();
Thread.sleep(2000);

driver.findElement(By.cssSelector("#inputUsername")).sendKeys("rahul");
driver.findElement(By.cssSelector("input[type='password']")).sendKeys("rahulshettyacademy");
driver.findElement(By.id("chkboxOne")).click();
driver.findElement(By.xpath("//button[@class='submit signInBtn']")).click();


	}

}
