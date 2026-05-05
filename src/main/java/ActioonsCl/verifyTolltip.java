package ActioonsCl;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class verifyTolltip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demoqa.com/tool-tips");
        WebElement totltip = driver.findElement(By.id("toolTipButton"));
		  JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView(true);", totltip);
		 Actions actions = new Actions(driver);
        Actions action = new Actions (driver);
        action.moveToElement(totltip)
        .perform();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement tooltip = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".tooltip-inner"))
        );

        // Capture tooltip text
        String tooltipText = tooltip.getText();
        System.out.println("Tooltip text: " + tooltipText);


	}

}
