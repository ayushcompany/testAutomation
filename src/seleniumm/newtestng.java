package seleniumm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;

public class newtestng {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stubWebDriver driver = new ChromeDriver();
		 WebDriver driver = new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		 String a=getpassword(driver);
		 driver.get("https://rahulshettyacademy.com/locatorspractice/");
		 driver.findElement(By.id("inputUsername")).sendKeys("rahul");
		 driver.findElement(By.name("inputPassword")).sendKeys(a);
		 driver.findElement(By.className("signInBtn")).click();
		 Thread.sleep(2000);
		 System.out.println(driver.findElement(By.tagName("p")).getText());
		 Assert.assertEquals(driver.findElement(By.tagName("p")).getText(),"You are successfully logged in.");
		 driver.findElement(By.xpath("//button[text()='Log Out']")).click();
		 driver.close();

	}
	public static String getpassword(WebDriver driver) throws InterruptedException {
		 driver.get("https://rahulshettyacademy.com/locatorspractice/");
		 driver.findElement(By.linkText("Forgot your password?")).click();
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("ius");
		 driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("ayushsheoran26@gmail.com");
		 driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("9812626042");
		 driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		 String passwordtext=driver.findElement(By.cssSelector("form p")).getText();
		 String[] passwordarray=passwordtext.split("'");
		 String password=passwordarray[1].split("'")[0];
		 return password;
	}

}
