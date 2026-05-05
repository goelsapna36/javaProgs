package letCodeWeb;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Waits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

      
            driver.manage().window().maximize();
           
            driver.get("https://letcode.in/waits");
            driver.manage().window().maximize();
          

            // Step 1: Click button to trigger alert
            driver.findElement(By.id("accept")).click();

            // Step 2: Wait for alert
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.alertIsPresent());

            // Step 3: Accept alert
            driver.switchTo().alert().accept();

            driver.quit();
        }
    }

