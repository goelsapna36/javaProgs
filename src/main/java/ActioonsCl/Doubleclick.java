package ActioonsCl;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Doubleclick {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/buttons");
        Actions actions = new Actions(driver);

		WebElement doubleclick = driver.findElement(By.id("doubleClickBtn"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);",doubleclick);
		Thread.sleep(3000);

		actions.doubleClick(doubleclick).perform();
		
		WebElement text = driver.findElement(By.id("doubleClickMessage"));
		String mssage = text.getText();
		if(mssage.equals("You have done a right click")) {
			System.out.println("✅ Right Click Message Verified");
        } else {
            System.out.println("Right Click Message Not Matched");
        }

        Thread.sleep(2000);
        driver.quit();
		}
		
	}


