package S_Practices;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class facebook {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		WebElement login =driver.findElement(By.name("login"));
      File src= login.getScreenshotAs(OutputType.FILE);
      File target = new File("C:\\Users\\dell\\Downloads\\loginbutton.png");
      FileUtils.copyFile(src,target);
				

	}

}
