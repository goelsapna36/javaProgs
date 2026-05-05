package letCodeWeb;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Maltiple {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

      
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            driver.get("https://letcode.in/selectable");

            Actions action = new Actions(driver);
            
            WebElement list= driver.findElement(By.xpath("//div[text()=' Playwright ']"));
            WebElement lis1t= driver.findElement(By.xpath("//div[text()=' Selenium ']"));
            action.keyDown(Keys.CONTROL)
            .click(list)
           .click(lis1t)
            .keyUp(Keys.CONTROL)
            .perform();
        }
    


	}

