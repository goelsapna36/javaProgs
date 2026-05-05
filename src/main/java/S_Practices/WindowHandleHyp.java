package S_Practices;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowHandleHyp {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html#google_vignette");

		// Parent window
		String parent = driver.getWindowHandle();

		// ============================
		// 1st Window
		// ============================

		WebElement openNew = driver.findElement(By.id("newWindowBtn"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", openNew);
		openNew.click();

		Set<String> handles1 = driver.getWindowHandles();
		Iterator<String> it1 = handles1.iterator();

		String p1 = it1.next();
		String c1 = it1.next();

		driver.switchTo().window(c1);
		System.out.println(driver.getCurrentUrl());
		driver.close();
		driver.switchTo().window(p1);
		



		// ============================
		// 2nd Tab
		// ============================

		Thread.sleep(2000);
		driver.findElement(By.id("newTabBtn")).click();

		Set<String> handles2 = driver.getWindowHandles();
		Iterator<String> it2 = handles2.iterator();

		String p2 = it2.next();
		String c2 = it2.next();

		driver.switchTo().window(c2);
		System.out.println(driver.getCurrentUrl());
		driver.close();
		driver.switchTo().window(p2);



		// ============================
		// 3rd Window (Multi Window)
		// ============================

		Thread.sleep(2000);
		driver.findElement(By.id("newWindowsBtn")).click();

		Set<String> handles3 = driver.getWindowHandles();
		Iterator<String> it3 = handles3.iterator();

		String p3 = it3.next();
		String c3 = it3.next();  // 2nd window
		String c4 = it3.next();  // 3rd window

		// open c3
		driver.switchTo().window(c3);
		System.out.println("Window 3 URL: " + driver.getCurrentUrl());
		driver.close();

		// open c4
		driver.switchTo().window(c4);
		System.out.println("Window 4 URL: " + driver.getCurrentUrl());
		driver.close();

		driver.switchTo().window(p3);
		
		//open maltiple tab
		Thread.sleep(2000);
		driver.findElement(By.id("newTabsBtn")).click();
		
		Set<String> malTab = driver.getWindowHandles();
		System.out.println("matiple tab"+ malTab);
		
		Iterator<String> it4 =malTab.iterator();
		String Pnewtab = it4.next();
		String Cnewtab = it4.next();
		String C1newtab = it4.next();

		driver.switchTo().window(Cnewtab);
		System.out.println("Window 3 URL: " + driver.getCurrentUrl());
		driver.close();
		
		driver.switchTo().window(C1newtab);
		System.out.println("Window 3 URL: " + driver.getCurrentUrl());
		driver.close();
		
		driver.switchTo().window(Pnewtab);
		
		// new tabwindows
		Thread.sleep(2000);
		driver.findElement(By.id("newTabsWindowsBtn")).click();
		Set<String> maltipletabwind = driver.getWindowHandles();
		System.out.println("matpli windiw tab"+maltipletabwind);
		Iterator<String> it5 =malTab.iterator();
		String Pnewtabwin = it4.next();
		String C1newtabwin = it4.next();
		String C2newtabwin = it4.next();
		String C3newtabwin = it4.next();
		String C4newtabwin = it4.next();
		
		driver.switchTo().window(C1newtabwin);
		System.out.println("Window 3 URL: " + driver.getCurrentUrl());
		driver.close();
		driver.switchTo().window(C2newtabwin);
		System.out.println("Window 3 URL: " + driver.getCurrentUrl());
		driver.close();
		driver.switchTo().window(C3newtabwin);
		System.out.println("Window 3 URL: " + driver.getCurrentUrl());
		driver.close();
		driver.switchTo().window(C4newtabwin);
		System.out.println("Window 3 URL: " + driver.getCurrentUrl());
		driver.close();
		driver.switchTo().window(Pnewtabwin);

	}

}
