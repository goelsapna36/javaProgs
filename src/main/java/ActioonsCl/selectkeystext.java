package ActioonsCl;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class selectkeystext {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get("https://demoqa.com/text-box");
	        
	        WebElement fullName=  driver.findElement(By.id("userName"));
	        JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("arguments[0].scrollIntoView(true);",fullName);
			Thread.sleep(3000);
	         fullName.sendKeys("sapna automation");
	         fullName.sendKeys(Keys.chord(Keys.CONTROL, "a"));
	         Thread.sleep(2000);
	         driver.quit();



	}

}
