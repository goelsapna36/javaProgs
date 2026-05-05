package S_Practices;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class ThreeWindow {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//Navigate to first URL
		driver.get("https://www.makemytrip.com/");
		//Navigate to second URL
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.irctc.co.in/nget/train-search");
		//Navigate to third URL
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.shopclues.com/");
		
		
		//String mainWindow = driver.getWindowHandle();
		//print all window ids
		Set<String> allwindow = driver.getWindowHandles();
		System.out.println(allwindow);
		
		//Iterator<String>child= allwindow.iterator();
		//store in list and then add all ids after we check index baced whitch on is removes 
		
		
//		List<String> handles= new ArrayList<>();
//		handles.addAll(allwindow);
//		
//		driver.switchTo().window(handles.get(0));
//		//i am close 0 index  window
//		driver.close();
//		Thread.sleep(2000);
//		driver.switchTo().window(handles.get(1));
//		Thread.sleep(2000);
//		driver.switchTo().window(handles.get(2));
//		Thread.sleep(2000);
		
		
		List<String> handles = new ArrayList<>(allwindow);

		for (int i = 0; i < handles.size(); i++) {
		    driver.switchTo().window(handles.get(i));
		    System.out.println("Now in window index : " + i);
		    Thread.sleep(1500);

		    if (i == 0) {   // close 0th index window
		        driver.close();
		        System.out.println("Closed window index : " + i);
		    }
		}
		
		
		driver.quit();
		

	}

}
