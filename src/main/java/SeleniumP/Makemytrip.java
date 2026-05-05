package SeleniumP;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Makemytrip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		
		
		
		//first time popup comig and close
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.cssSelector(".commonModal__close")).click();
		
//		//print make my trip logo
//				WebElement logo = driver.findElement(By.xpath("//img[contains(@alt,'MakeMyTrip')]"));
//				String Mlogo= logo.getAttribute("scr");
//				System.out.println(Mlogo);

    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
              // click on delhi 
		WebElement dropdwn =driver.findElement(By.xpath("//label[@for='fromCity']"));
		dropdwn.click();
		
		// after click then send mumbai in text box 
		WebElement textbox =  driver.findElement(By.xpath("//input[@placeholder='From']"));
		textbox.clear();
		textbox.sendKeys("Mombai");
		
		
		// WAIT FOR DROPDOWN LIST
    	List<WebElement> suggestions = driver.findElements(By.xpath("//ul[@class='react-autosuggest__suggestions-list']/li"));
    	
    	for(WebElement option :suggestions) {
    		System.out.println(option.getText());
    		if(option.getText().equalsIgnoreCase("surat"));
    		option.click();
    	}
    	        
		

		//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10)); ////ul[@class='react-autosuggest__suggestions-list']/li
		
//		List<WebElement> list=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//ul[@class='react-autosuggest__suggestions-list']/li")));
//		for(WebElement text :list) {
//			if(text.getText().equalsIgnoreCase("Surat, India"));
//			//System.out.println(text.getText());
//			text.click();
//			//break;
//		}
		

	}

}
