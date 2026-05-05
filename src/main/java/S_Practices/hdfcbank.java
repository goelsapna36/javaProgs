package S_Practices;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class hdfcbank {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.hdfc.bank.in/");
		String parentw= driver.getWindowHandle();
		System.out.println(parentw);
		WebElement login =driver.findElement(By.xpath("//button[@class='btn btn-primary btnLogin jsOpenmenu']"));
		login.click();
		
		driver.findElement(By.xpath("//span[text()='Netbanking']")).click();
		Thread.sleep(2000);
		 Set<String>allwindow = driver.getWindowHandles();
		 ////input[@class='form-control text-muted']
		 Iterator <String>itr1=allwindow.iterator();
		 String pc=itr1.next();
		 String c1=itr1.next();
		 driver.switchTo().window(c1);
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        WebElement userIdField = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@class='form-control text-muted']"))
	        );

	        userIdField.sendKeys("ci33");
 
				
		

	}

}
