package S_Practices;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class NoukriWebsiteAutomate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/registration/createAccount?othersrcp=23531&wExp=N&utm_source=google&utm_medium=cpc&utm_campaign=Brand&gclsrc=aw.ds&gad_source=1&gad_campaignid=19863995494&gbraid=0AAAAADLp3cGxGr3ZfXHEwBqMUV4M1Nl-B&gclid=Cj0KCQiAxJXJBhD_ARIsAH_JGjgg_CB32q-fGHQe0h60ubjVY6mblhPp0pERUbHnDOpAe_9Q3TzUW9QaAqmXEALw_wcB");
		
		String parrentwindow = driver.getWindowHandle();
		System.out.println(parrentwindow);
		driver.findElement(By.xpath("//span[text()='Google']")).click();
		
		Set<String> parentchild = driver.getWindowHandles();
		System.out.println(parentchild);
		
		Iterator<String>pc=parentchild.iterator();
		
		String parent=pc.next();
		String child = pc.next();
		driver.switchTo().window(child);
		
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("goelsapna36@gmail.com");
		driver.quit();
		

	}

}
