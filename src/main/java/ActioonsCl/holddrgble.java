package ActioonsCl;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class holddrgble {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get("https://jqueryui.com/droppable");

	        // Switch to iframe
	        WebElement frame = driver.findElement(By.className("demo-frame"));
	        driver.switchTo().frame(frame);

	        // Locate draggable element
	        WebElement draggable = driver.findElement(By.id("draggable"));
	        Thread.sleep(2000);
	        // Click and hold
	        Actions actions = new Actions(driver);
	        actions.clickAndHold(draggable)
	               .pause(Duration.ofSeconds(2))
	               .perform();

	        System.out.println("Element clicked and held successfully");

	        Thread.sleep(2000); // 
	        driver.quit();
	    }
	}
