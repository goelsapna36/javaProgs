package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class loginclasswithdataprovider {
	
	 @Test(dataProvider = "create")
	    public void test(String username, String password) {
	        WebDriver driver = new ChromeDriver();
	        driver.get("https://practicetestautomation.com/practice-test-login/");
	        driver.findElement(By.id("username")).sendKeys(username);
	        driver.findElement(By.id("password")).sendKeys(password);
	        driver.findElement(By.id("submit")).click();
	        driver.close();
	    }
    @DataProvider( name ="create")
    public Object[][] dataset1() {

       
        return new Object[][]{
        	{"student","Password123"},
        	{"incorrectUser ","Password123"},
        	{"student","incorrectPassword"}
        };
		
        
    }
}


