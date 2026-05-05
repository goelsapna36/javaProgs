package letCodeWeb;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowhandle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        

        driver.get("https://letcode.in/window");
        String parrentwindow = driver.getWindowHandle();
		System.out.println(parrentwindow);
        driver.findElement(By.id("home")).click();
        
        Set<String>parentchild=driver.getWindowHandles();
        System.err.println(parentchild);
        WebElement text= driver.findElement(By.cssSelector(".title.has-text-centered"));
		   System.out.println(text.getText());
        
      
        
		

	}

}
