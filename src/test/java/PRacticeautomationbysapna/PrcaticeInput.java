package PRacticeautomationbysapna;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PrcaticeInput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practice.expandtesting.com/inputs");
		
		driver.findElement(By.id("input-number")).sendKeys("3434");
		driver.findElement(By.id("input-text")).sendKeys("sapna");
		driver.findElement(By.id("input-password")).sendKeys("Sapna@3434");
	   WebElement dateInput=driver.findElement(By.id("input-date"));
		dateInput.clear();
		dateInput.sendKeys("01/02/2026");  // format depends on the website
		dateInput.sendKeys(Keys.ENTER);
		
		driver.findElement(By.id("btn-display-inputs")).click();
		
		WebElement actualElement=driver.findElement(By.xpath("//div[@class='col-md-4'][1]"));
		WebElement expectedElement=driver.findElement(By.xpath("//div[@class='col-md-4'][2]"));
		String actualValue = actualElement.getAttribute("value");
		String expectedValue = expectedElement.getAttribute("value");
		Assert.assertEquals(actualValue, expectedValue,"The texts of both elements are not equal!");
		System.out.println("everthing pass");
		driver.quit();


	}

}
