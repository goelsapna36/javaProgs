package letCodeWeb;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class free {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://letcode.in/home");
		List<WebElement> productNames = driver.findElements(By.xpath("//div[@class='card']//header"));

		for (WebElement list : productNames) {
		    String name = list.getText();
		    System.out.println("Found product: " + name);
		    
		    

		    if (name.contains("Solid Gold")) {   // better matching
		        JavascriptExecutor js = (JavascriptExecutor) driver;
		        js.executeScript("arguments[0].scrollIntoView(true)", list);
		        js.executeScript("window.scrollBy(0, -150)");
		        Thread.sleep(1000);
		        list.click();

		    }
		}


	}

}
