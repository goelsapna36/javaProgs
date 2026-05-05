package frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class QademoFreams {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
	       // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://demoqa.com/frames");
	        int totalFrames = driver.findElements(By.tagName("iframe")).size();
	        System.out.println("Total iframes on page: " + totalFrames);
	        
	        driver.switchTo().frame("frame1");
	        WebElement fr = driver.findElement(By.id("sampleHeading"));
	        System.out.println(fr.getText());
	        //back to main page
	        driver.switchTo().defaultContent();
	        
	        driver.switchTo().frame("frame2");
	        System.out.println("freamtext"+ driver.findElement(By.id("sampleHeading")).getText());

	        // back to main page
	        driver.switchTo().defaultContent();

	        driver.quit();

	        

	        

	}

}
