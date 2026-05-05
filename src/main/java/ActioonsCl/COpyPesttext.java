package ActioonsCl;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class COpyPesttext {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get("https://demoqa.com/text-box");
	        WebElement fullName=  driver.findElement(By.id("userName"));
	        fullName.sendKeys("sapna@gmail.com");
	        JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("arguments[0].scrollIntoView(true);",fullName);
			Thread.sleep(3000);
			   // Step 2: CTRL + A (Select All)
	        fullName.sendKeys(Keys.chord(Keys.CONTROL, "a"));
	        

	        // Step 3: CTRL + C (Copy)
	        fullName.sendKeys(Keys.chord(Keys.CONTROL, "c"));
	        fullName.clear();
	        WebElement useremail=  driver.findElement(By.id("userEmail"));

	        useremail.sendKeys(Keys.CONTROL,"v");
	        Thread.sleep(2000);
	}

}
