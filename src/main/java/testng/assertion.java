package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class assertion {
	@Test
	public void Testtitle() {
		 WebDriver driver = new ChromeDriver();
	        driver.get("https://www.amazon.in/");

	        String act = driver.getTitle();

	        Assert.assertTrue(act.contains("Amazon"));

	        driver.quit();
	    }
}