package letCodeWeb;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class letcodeWebsite {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://letcode.in/shadow");
		driver.navigate().refresh();
		Thread.sleep(2000);
	
		WebElement shadow= driver.findElement(By.id("open-shadow"));
		SearchContext  sc = shadow.getShadowRoot();

		WebElement firstname= sc.findElement(By.cssSelector("#fname"));
		firstname.sendKeys("test");
	   Thread.sleep(1000);
		Actions action = new Actions(driver);
	    action.sendKeys(Keys.TAB).sendKeys("test1");
		action.sendKeys(Keys.TAB).sendKeys("test@gmail.com").build().perform();
	 
		
	    
	    
		
		
		
	}

}
