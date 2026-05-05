import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class fileupload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practice.expandtesting.com/upload");
		
		driver.findElement(By.id("fileInput")).sendKeys("C:\\Users\\dell\\Downloads\\column_wise_mixed_template (19).csv");
         driver.findElement(By.id("fileSubmit")).click();
	}

}
