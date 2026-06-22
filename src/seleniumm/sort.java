package seleniumm;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class sort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		
		driver.findElement(By.xpath("//tr/th[1]")).click();
		
		List<WebElement> fruits=driver.findElements(By.xpath("//tr/td[1]"));
		
		List<String> orignal=fruits.stream().map(s->s.getText()).collect(Collectors.toList());
		
		List<String>sorted=orignal.stream().sorted().collect(Collectors.toList());
		
		Assert.assertTrue(orignal.equals(sorted));
		
		System.out.println(sorted);

	}

}
