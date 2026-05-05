package frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class maltiselect {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
	       // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://demoqa.com/nestedframes");
	        int totalFrames = driver.findElements(By.tagName("iframe")).size();
	        System.out.println("Total iframes on page: " + totalFrames);
	        
	        driver.switchTo().frame("frame1");
	        System.out.println("Parent: " + driver.findElement(By.tagName("body")).getText());
	        
              driver.switchTo().frame(0);
           // Step 4: Read Child frame text
              String childText = driver.findElement(By.tagName("p")).getText();
              System.out.println("Child Frame Text: " + childText);
              
              driver.switchTo().parentFrame();
              driver.switchTo().defaultContent();
              driver.quit();

	}

}
