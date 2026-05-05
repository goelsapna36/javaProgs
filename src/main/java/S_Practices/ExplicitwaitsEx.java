package S_Practices;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitwaitsEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//button[text()='Start']
		
		WebDriver driver = new ChromeDriver();
		//driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		
		driver.findElement(By.xpath("//button[text()='Start']")).click();
		
		// wait until loader disappear 
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loading")));
		// wait until text is visible 
		WebElement s=wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//h4[text()='Hello World!']")));
		System.out.println(s.getText());
			
		driver.quit();

	}

}
