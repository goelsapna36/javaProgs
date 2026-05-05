package letCodeWeb;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class alertclass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://letcode.in/alert");
        driver.findElement(By.id("accept")).click();
        Alert alert = driver.switchTo().alert();
        System.out.println(alert.getText());
        alert.accept();
        
        
        driver.findElement(By.id("confirm")).click();
        Alert confirm = driver.switchTo().alert();
        System.out.println(confirm.getText());
        confirm.accept();
        
        driver.findElement(By.id("prompt")).click();
        Alert prompt = driver.switchTo().alert();
        prompt.sendKeys("sapna");
        System.out.println("Prompt Msg: " + prompt.getText());
        prompt.accept();
        driver.findElement(By.id("modern")).click();
        Thread.sleep(1000);
       // driver.findElement(By.xpath("//p[@class='title']")).click();
        driver.quit();
    

	}

}
