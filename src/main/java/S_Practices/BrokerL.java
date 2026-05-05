package S_Practices;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrokerL {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        
        // Maximize the browser
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        List<WebElement> ls = driver.findElements(By.tagName("a"));
        System.out.println(ls.size());
        
        for(WebElement e:ls) {
       String links= 	e.getAttribute("href");
       System.out.println(links);
       
       if(links==null||links.isEmpty()) {
    	   continue;
       }
       HttpURLConnection hc=(HttpURLConnection) new URL(links).openConnection();
       hc.connect();
       if(hc.getResponseCode()>=400) {
    	   System.out.println("this link is brokern");
       }else {
    	   System.out.println("this linke not brokern");
       }
        	
        }
        

	}

}
