package S_Practices;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazoneSelectlaptopHp {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		WebElement Search= driver.findElement(By.id("twotabsearchtextbox"));
		Search.sendKeys("laptop");
		Thread.sleep(1000);
		driver.findElement(By.id("nav-search-submit-button")).click();
		driver.findElement(By.xpath("//span[text()='HP']/ancestor::a")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Lenovo']/ancestor::a")).click();
		Thread.sleep(2000);



	}

}
