package seleniumm;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class scope {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		System.out.println(driver.findElements(By.tagName("a")).size());
		WebElement footer=driver.findElement(By.id("gf-BIG"));
		System.out.println(footer.findElements(By.tagName("a")).size());
		
		WebElement column=footer.findElement(By.xpath(".//table/tbody/tr/td[1]/ul"));
		List<WebElement> links=column.findElements(By.tagName("a"));
		System.out.println(links.size());
		

		String clicks=Keys.chord(Keys.COMMAND,Keys.ENTER);

		
		
		
		for(int i=1;i<links.size();i++) {
			links.get(i).sendKeys(clicks);
			
			
			
		}
		

	}

}
