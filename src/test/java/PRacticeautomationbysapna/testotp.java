package PRacticeautomationbysapna;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class testotp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Email Address: practice@expandtesting.com
		//OTP Code: 214365
		//btn-send-otp
		//email
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practice.expandtesting.com/otp-login");
		driver.findElement(By.id("email")).sendKeys("practice@expandtesting.com");
		

		WebElement otpv=driver.findElement(By.id("btn-send-otp"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", otpv);
		
		
		WebElement otpmsg = driver.findElement(By.xpath("//p[@id='otp-message']"));
		String actulotpmsg=otpmsg.getText();
		String expotpmsg ="We've sent an OTP code to your email: practice@expandtesting.com";
		Assert.assertEquals(actulotpmsg.equalsIgnoreCase(expotpmsg), "it is not match ");
		
		driver.findElement(By.id("otp")).sendKeys("214365");
		driver.findElement(By.id("btn-send-verify")).click();
		
	}

}
