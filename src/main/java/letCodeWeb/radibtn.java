package letCodeWeb;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class radibtn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://letcode.in/radio");
         WebElement rediobtn=driver.findElement(By.id("yes"));
         rediobtn.click();
         boolean selected=rediobtn.isEnabled();
         System.out.println("Yes radio selected? " + selected);
         
         WebElement disabledRadio = driver.findElement(By.id("maybe"));
         System.out.println("Is 'Maybe' button enabled? " + disabledRadio.isEnabled());

		

	}

}
