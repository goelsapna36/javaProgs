package S_Practices;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class tablePr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();   // browser yahin open
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
       List< WebElement >header =driver.findElements(By.xpath("//table[@name='BookTable']//th"));
       System.out.println(header.size());
       Assert.assertEquals(header.size(), 4);
		
       boolean status = false;
		for(WebElement e:header) {
			String value=e.getText();
			System.out.println("Header: '" + value + "'");
			if(value.equalsIgnoreCase("Subject")) {
				status = true;
				break;
			}
			
			

	}
		System.out.println("Is 'Subject' header present? " + status);
		
		WebElement ts=driver.findElement(By.xpath("//td[text()='Learn JS']/following-sibling::td[3]"));
		System.out.println(ts.getText());

}
}
