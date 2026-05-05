package S_Practices;

import java.time.Duration;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class ExmapleFluentwait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		//driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("iphone");
		Wait<WebDriver>wait = new FluentWait<>(driver)
				.withTimeout(Duration.ofSeconds(30))
				.pollingEvery(Duration.ofSeconds(2))
				.ignoring(NoSuchElementException.class);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 128 GB)']")).click();
		String p = driver.getWindowHandle();
		System.out.println(p);
		
		Set<String>child = driver.getWindowHandles();
		Iterator<String>it =child.iterator();
		String pw=it.next();
		String cw=it.next();
		//button[@class='dSM5Ub ugg2XR IUmgrZ']
		driver.switchTo().window(cw);
		driver.findElement(By.xpath("//button[@class='dSM5Ub ugg2XR IUmgrZ']")).click();
		//temprory validation 
		WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'out of stock')]")
                )
        );
		 System.out.println("Validation message: " + message.getText());
		driver.switchTo().window(pw);
		driver.quit();

		
	}

}
