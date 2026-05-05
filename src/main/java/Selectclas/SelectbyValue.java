package Selectclas;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectbyValue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/dropdown");
        
        
        WebElement value=driver.findElement(By.id("dropdown"));
        System.out.println(value.getText());
        Select select = new Select(value);
        select.selectByValue("2");
        WebElement defaultOption = select.getFirstSelectedOption();
        System.out.println("massege"+defaultOption.getText());
        driver.quit();

        
        

	}

}
