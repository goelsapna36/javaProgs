 package S_Practices;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calenders {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-handle-calendar-in-selenium.html");
		driver.findElement(By.id("datepicker")).click();
		
		Thread.sleep(2000);
		
		String amonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		String ayear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
		
		while(!(amonth.equals("July")&& ayear.equals("2026"))) {
			
			
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
			
			amonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			ayear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			

		}
		driver.findElement(By.xpath("//a[text()='23']")).click();
		//driver.quit();
		
		
	}

}
