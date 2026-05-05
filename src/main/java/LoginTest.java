import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {
	WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get("https://automationexercise.com/");
    }
    @Test
    public void loginpage() {
    	
    	 // 1. Verify home page
        String expectedUrl = "https://automationexercise.com/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl, "Home page not visible");
        //click on login/sinup page
        driver.findElement(By.xpath("//*[text()=' Signup / Login']")).click();
        
        // verify the login page text is isible
        String actual= driver.findElement(By.xpath("//h2[normalize-space()='Login to your account']")).getText();
        String exp = "Login to your account";
        Assert.assertTrue(actual.equalsIgnoreCase(exp),"this is not  pass");
       
     
      driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys(" goelsapna83ess3228880s6@gmail.com");
      driver.findElement(By.xpath(" //input[@data-qa='login-password']")).sendKeys("Love@4499");
      driver.findElement(By.xpath(" //button[normalize-space()='Login']")).click();    	
    }

}
