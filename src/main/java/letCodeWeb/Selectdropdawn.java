package letCodeWeb;

import java.awt.Desktop.Action;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Selectdropdawn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

	        driver.get("https://letcode.in/dropdowns");
	        WebElement selectFruit = driver.findElement(By.id("fruits"));
	        Select select    = new Select(selectFruit);
	        select.selectByVisibleText("Orange");
	        System.out.println("select fruit"+select.isMultiple());
	        
	        WebElement superid = driver.findElement(By.id("superheros"));
	        Select hero    = new Select(superid);
	        System.out.println("super :"  +hero.isMultiple());
	     // Select multiple options
	        hero.selectByVisibleText("Iron Man");
	        hero.selectByVisibleText("Batman");
	        hero.selectByIndex(3); // Example
	        
	        
	        List<WebElement> alloption=hero.getOptions();
	        System.out.println("avalaibale");
	        for(WebElement lists :alloption) {
	        	System.out.println(lists.getText());
	        }
	        
	        WebElement lngId =driver.findElement(By.id("lang"));
	        Select lngselect    = new Select(lngId);
	        lngselect.selectByValue("py");
	       
	        WebElement firstSelected = lngselect.getFirstSelectedOption();
	        System.out.println("First selected language: " + firstSelected.getText());
	        
	        
	   
	        
	}

}
