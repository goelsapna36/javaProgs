package letCodeWeb;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class InputLetcod {

 public static void main(String[] args) {
    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

    driver.get("https://letcode.in/edit");

    // 1. sendKeys()
    WebElement fullName = driver.findElement(By.id("fullName"));
    fullName.sendKeys("Sapna");

    // 2. Keyboard TAB to move to next field
    fullName.sendKeys(Keys.TAB);

    // 3. getAttribute()
    WebElement joinField = driver.findElement(By.id("join"));
    joinField.sendKeys("SapnaJoin");
    String value = joinField.getAttribute("value");
    System.out.println("Value entered in join field: " + value);

    // 4. clear()
    WebElement clearField = driver.findElement(By.id("clearMe"));
    clearField.sendKeys("TemporaryText");
    clearField.clear();
    clearField.sendKeys("Sapna");

    // 5. isEnabled()
    WebElement disabledField = driver.findElement(By.id("noEdit"));
    if (disabledField.isEnabled()) {
        System.out.println("Disabled field is enabled");
    } else {
        System.out.println("Disabled field is actually disabled");
    }

    //driver.quit();
}




		

	}


