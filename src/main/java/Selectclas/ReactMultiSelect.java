package Selectclas;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReactMultiSelect {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demoqa.com/select-menu");

        // Open multiselect dropdown
        WebElement dropdown = driver.findElement(
                By.xpath("//div[text()='Select...']")
        );
        dropdown.click();

        // Select options
        driver.findElement(By.xpath("//div[text()='Green']")).click();
        Thread.sleep(500);

        driver.findElement(By.xpath("//div[text()='Blue']")).click();
        Thread.sleep(500);

        driver.findElement(By.xpath("//div[text()='Black']")).click();

        System.out.println("Green, Blue and Black selected successfully");

        driver.quit();
    }
}

