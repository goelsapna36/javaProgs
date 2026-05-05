package S_Practices;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class letskodeitWeb {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.letskodeit.com/practice");
		 WebElement hide =driver.findElement(By.id("hide-textbox"));
		 hide .click(); 
				 
		JavascriptExecutor js =(JavascriptExecutor)driver;
		
		js.executeScript("document.getElementById('show-textbox').value='hello'");
	   
		
		

	}

}
