package letCodeWeb;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Draggable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	

		        // 1️⃣ Setup ChromeDriver
		        WebDriverManager.chromedriver().setup();
		        WebDriver driver = new ChromeDriver();

		      
		            driver.manage().window().maximize();
		            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		            driver.get("https://letcode.in/draggable"); // LetCode drag-and-drop page

		            

		            // 3️⃣ Locate the draggable element (the one inside the dotted container)
		            WebElement draggable = driver.findElement(By.id("sample-box")); // Adjust id if different

		            Point location = draggable.getLocation();
		            int startX = location.getX();
		            int startY = location.getY();

		            // Drag element 150px right and 50px down
		            new Actions(driver)
		            .dragAndDropBy(draggable, 200, 100) // 200px right, 100px down
	                .perform();
		        
		}

	}

