package letCodeWeb;

import org.openqa.selenium.Point; 
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Short {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

      
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            driver.get("https://letcode.in/sortable");

            Actions action = new Actions(driver);

            // 1 Locate all To Do items
            List<WebElement> todoItems = driver.findElements(By.cssSelector("#cdk-drop-list-0 .kanban-item"));

            // 2 Get first To Do item
            WebElement firstTodo = todoItems.get(0);

            //  Locate Done column
            WebElement doneColumn = driver.findElement(By.id("cdk-drop-list-1"));

            // 4Get Done column location
            Point targetLocation = doneColumn.getLocation();
            int xOffset = targetLocation.getX();
            int yOffset = targetLocation.getY();

            // Drag & drop the first item
            action
                .moveToElement(firstTodo)
                .clickAndHold()
                .moveByOffset(xOffset, yOffset)
                .release()
                .perform();


	}

}
