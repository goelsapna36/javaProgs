package ActioonsCl;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/menu");
        

        WebElement mainItem2 = driver.findElement(By.xpath("//a[text()='Main Item 2']"));
        WebElement subSubList = driver.findElement(By.xpath("//a[text()='SUB SUB LIST »']"));
        WebElement subSubItem1 = driver.findElement(By.xpath("//a[text()='Sub Sub Item 1']"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);",mainItem2);
		Thread.sleep(3000);
		
		//a[text()='Main Item 2']
		//a[text()='SUB SUB LIST »']
		//a[text()='Sub Sub Item 2']
		Actions actions = new Actions(driver);
		actions.moveToElement(mainItem2)
		.moveToElement(subSubList)
		.moveToElement(subSubItem1)
		.click()
		.build()
		.perform();
		

	}

}
