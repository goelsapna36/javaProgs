package S_Practices;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class flipkartcrall {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		
		// close login popup
//		try {
//		    driver.findElement(By.xpath("//span[text()='✕']")).click();
//		} catch(Exception e) {}

		WebElement flip=driver.findElement(By.xpath("//a[text()='Contact Us']"));
//		Point p = flip.getLocation();
//		int x = p.getX();
//		int y = p.getY();
		
		
		JavascriptExecutor  js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", flip);
		                

	}
}
