package S_Practices;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class flipkart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
//		List <WebElement> links = driver.findElements(By.tagName("a"));
//		//div._1ZMrY_
//		
//		System.out.println(links.size());
//		for (WebElement link : links) {
//			System.out.println(link.getText());
//		}
		
		
		WebElement dropdwn = driver.findElement(By.id("twotabsearchtextbox"));
		dropdwn.sendKeys("mobile");
		
		List<WebElement> options= driver.findElements(By.xpath("//div[@class='two-pane-results-container']/div/div"));
		
		for(WebElement text:options ) {
			System.out.println(text.getText());
			if(text.getText().equalsIgnoreCase("mobile stand for desk")) {
				text.click();
				break;
			}
		
			
			
		}
			
		
		
		
		

	}

}
