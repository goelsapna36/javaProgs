package SeleniumP;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class rowcloumtable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2021/08/webtable-in-html.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Get all table headers
		List<WebElement> tableRow = driver.findElements(By.xpath("//table[contains(@id,'customers')]/tbody/tr"));

		// Print count
		System.out.println("Number of rows: " + tableRow.size());

	}

}
