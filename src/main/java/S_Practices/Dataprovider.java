package S_Practices;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataprovider {


		// TODO Auto-generated method stub
		  @DataProvider
		    public Object[][] data() {
		        return new Object[][]{
		            {"Delhi Qutub Minar"},
		            {"Agra Taj Mahal"},
		            {"Jaipur Hawa Mahal"},
		            {"Mumbai Gateway of India"}
		        };
		    }
		  @Test(dataProvider = "data")
		    public void googleSearch(String text) throws InterruptedException {
			 

		        WebDriver driver = new ChromeDriver();   // browser yahin open
		        driver.manage().window().maximize();
		        driver.get("https://www.google.com");

		        driver.findElement(By.id("searchbox")).sendKeys(text);
		        driver.findElement(By.id("searchbox")).sendKeys(Keys.ENTER);

		        Thread.sleep(2000); 
		        // sirf samjhane ke liye
		       driver.quit();
		    }
		}






