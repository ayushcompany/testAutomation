package seleniumm;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ecomerce {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		List<WebElement>products=driver.findElements(By.xpath("//h4[@class='product-name']"));
		
		
		
	
		int j=0;
	
		
		for(int i=0;i<products.size();i++) {
			String[] item={"Cucumber","Brocolli","Beetroot"};
			
			List<String> itemList= Arrays.asList(item);
			String[] name=products.get(i).getText().split("-");
			String format=name[0].trim();
		
			
					if(itemList.contains(format)) {
						driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
						j++;
						if(j==3) {
							break;
						}
					}
		}

	}

}
