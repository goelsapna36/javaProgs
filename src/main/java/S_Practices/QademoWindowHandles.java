package S_Practices;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class QademoWindowHandles {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/browser-windows");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String parrentwindow = driver.getWindowHandle();
		System.out.println(parrentwindow);
		//parent window id get
		
		//click to new tab
		WebElement newTab = driver.findElement(By.xpath("//button[text()='New Tab']"));
		
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);",newTab);
		Thread.sleep(2000);
		newTab.click();
		//handles parent and child window
		Set<String>parentchild=driver.getWindowHandles();
		System.out.println(parentchild);
		//itrrat the parent and child widow thro next
		Iterator<String> pc= parentchild.iterator();
		    String parent=pc.next();
		    String child=pc.next();
		    driver.switchTo().window(child);
		   WebElement text= driver.findElement(By.id("sampleHeading"));
		   System.out.println(text.getText());
		   driver.close();
		   
	       driver.switchTo().window(parent);
		   System.out.println("back to parent page");
		   
		   
//		     //NEw window 
		   driver.findElement(By.id("windowButton")).click();
		   //driver.manage().window().maximize();
		   
		   Set<String>parentnewTab=driver.getWindowHandles();
		   Iterator<String> pc1= parentnewTab.iterator();
		   String windowparent=pc1.next();
		    String windowchild=pc1.next();
		    driver.switchTo().window(windowchild);
		    driver.close(); // close child window

		    driver.switchTo().window(windowparent); // <-- switch to parent before doing anything
		    System.out.println("back to parent pagen after window");

		   
			
			//new window massage
			
			driver.findElement(By.id("messageWindowButton")).click();
			
			Set<String>NewwindowMassage = driver.getWindowHandles();
			Iterator<String>pc2= NewwindowMassage.iterator();
			String ParentnewWindowmasag = pc2.next();
			String childnewWindowmasag = pc2.next();
			driver.switchTo().window(childnewWindowmasag);
			

			driver.close();

			driver.switchTo().window(ParentnewWindowmasag); // switch back to parent
			System.out.println("back to parent page after window message");
			//driver.quit();
					    
		
		
		
		
		

	}

}
