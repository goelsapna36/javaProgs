package PRacticeautomationbysapna;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestLogin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practice.expandtesting.com/login");
		driver.findElement(By.id("username")).sendKeys("practice");
		driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
		driver.findElement(By.id("login")).submit();
        WebElement usernameHeading = driver.findElement(By.xpath("//h3[@id='username']"));
        Assert.assertTrue(usernameHeading.isDisplayed(), "Username heading is not visible on the page!");
        System.out.println("Heading is visible: " + usernameHeading.getText());

	}

}
