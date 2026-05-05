package frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedFream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
       // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/nested_frames");
        int totalFrames = driver.findElements(By.tagName("iframe")).size();
        System.out.println("Total iframes on page: " + totalFrames);
        //freams witch to top
        
        driver.switchTo().frame("frame-top");
        //switch to left
        driver.switchTo().frame("frame-left");
        //print body
        System.out.println("Left: " + driver.findElement(By.tagName("body")).getText());
        //freams witch to top
        
        // back to parent (frame-top)
        driver.switchTo().parentFrame();
        driver.switchTo().frame("frame-middle");
        System.out.println("Middle: " + driver.findElement(By.id("content")).getText());
  //freams witch to top
        
        // back to parent (frame-top)
        driver.switchTo().parentFrame();
        driver.switchTo().frame("frame-right");
        System.out.println("right: " + driver.findElement(By.tagName("body")).getText());
        
        // back to parent (frame-top)
        // back to main page
        driver.switchTo().defaultContent();
        driver.switchTo().frame("frame-bottom");
        System.out.println("Bottom: " + driver.findElement(By.tagName("body")).getText());
        


	}

}
