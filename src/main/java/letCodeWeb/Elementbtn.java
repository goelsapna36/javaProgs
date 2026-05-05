package letCodeWeb;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Elementbtn {


public static void main(String[] args) {

    // Setup ChromeDriver
    WebDriverManager.chromedriver().setup();
    WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://letcode.in/elements");

        // 1️ Type and Enter your LetCode username
        WebElement usernameInput = driver.findElement(By.name("username"));
        usernameInput.sendKeys("goelsapna36");
        driver.findElement(By.id("search")).click();

        //  Validate that user has a profile image
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement profileImage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[contains(@src,'avatar')]"))
        );
        Assert.assertTrue(profileImage.isDisplayed(), "Profile image is not displayed");
        System.out.println(" Profile image is displayed successfully.");

        //  Print the user name & designation
        WebElement name = driver.findElement(By.xpath("//p[contains(text(),'Sapna')]"));
        WebElement designation = driver.findElement(By.xpath("//p[@class='ng-star-inserted']"));
        System.out.println("User Name: " + name.getText());
        System.out.println("Designation: " + designation.getText());

        
    }
}



