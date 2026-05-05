package S_Practices;

import org.openqa.selenium.Point;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class scrollvartcal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		WebElement feb=driver.findElement(By.xpath("//a[text()='Facebook']"));
		 Point p = feb.getLocation();
		 int x = p.getX();
		 int y =p.getY();
		
		JavascriptExecutor  js = (JavascriptExecutor )driver;
		js.executeScript("window .scrollBy(0, "+y+")");
		
		//js.executeScript("window .scrollBy(0, "+-y+")");
	
		
		
	}

}
