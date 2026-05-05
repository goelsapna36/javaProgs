package SeleniumP;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Maltiselectioncolom {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/select-menu");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 1. Locate dropdown
        WebElement drop = driver.findElement(By.xpath("//div[text()='Select...']"));

        // Scroll into view
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true)", drop);

        // Open dropdown
        drop.click();

        // 2. Saare options fetch karo
        List<WebElement> allOptions = driver.findElements(
                By.xpath("//div[contains(@class,'menu')]//div[@class=' css-11unzgr']//div")
        );

        // 3. Print all options (same as getOptions())
        System.out.println("Total options: " + allOptions.size());

        for (WebElement option : allOptions) {
            System.out.println(option.getText());
        }
        

        driver.quit();
    }
}
