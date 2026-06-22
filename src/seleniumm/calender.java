package seleniumm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class calender {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		int date=28;
		int month=1;
		String year="2026";
		driver.findElement(By.cssSelector(".react-date-picker__inputGroup")).click();
		driver.findElement(By.cssSelector(".react-calendar__navigation__label__")).click();
		driver.findElement(By.cssSelector(".react-calendar__navigation__label__")).click();
		driver.findElement(By.cssSelector("//button[text()='"+year+"']")).click();
		driver.findElements(By.cssSelector(".react-calendar__tile")).get(month-1).click();
		driver.findElement(By.cssSelector("//abbr[text()='"+date+"']"));
		
		
	}

}
