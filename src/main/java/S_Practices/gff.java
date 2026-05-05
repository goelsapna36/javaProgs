package S_Practices;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class gff {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.get("https://www.flipkart.com/");
		        
		        List<WebElement> links = driver.findElements(By.tagName("a"));
		        for(WebElement link : links) {
		            System.out.println(link.getText());
		        }

		    }
		}


	

