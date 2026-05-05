import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dawnload {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//a[normalize-space()='1770114500930_ajith mady.jpg']]
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 // Open the download page
        driver.get("https://practice.expandtesting.com/download");

      
    }
}