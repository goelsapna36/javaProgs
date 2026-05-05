package PRacticeautomationbysapna;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dynamicTable {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practice.expandtesting.com/dynamic-table#google_vignette");
		
		String chromeCPU = driver.findElement(By.xpath("//td[text()='Chrome']/parent::tr/td[3]")).getText();
		System.out.println(chromeCPU);
		String labelText = driver.findElement(
			    By.cssSelector("#chrome-cpu")
			).getText();

			


	}

}
