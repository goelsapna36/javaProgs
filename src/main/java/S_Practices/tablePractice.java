package S_Practices;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class tablePractice {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2021/08/webtable-in-html.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Get all table headers
		List<WebElement> tableHeaders = driver.findElements(By.xpath("//table[@id='customers']//th"));

		// Print count
		System.out.println("Number of headers: " + tableHeaders.size());

		// Assertion
		Assert.assertEquals(tableHeaders.size(), 5);
		boolean status = false;

		for (WebElement e : tableHeaders) {
			String value = e.getText().trim();
			System.out.println("Header: '" + value + "'");
			if (value.equalsIgnoreCase("Country")) {
				status = true;
				break;
			}
		}

		System.out.println("Is 'Country' header present? " + status);
	}
}