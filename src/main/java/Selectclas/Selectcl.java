package Selectclas;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Selectcl {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/select-menu");
		//	oldSelectMenu
		WebElement old = driver.findElement(By.id("oldSelectMenu"));
		Select sb = new Select(old); 
		sb.selectByVisibleText("Purple");
		List<WebElement >list = sb.getOptions();
		for(WebElement option  :list) {
			System.out.println(option.getText());
			
		}
		driver.quit();
      

	}

}
