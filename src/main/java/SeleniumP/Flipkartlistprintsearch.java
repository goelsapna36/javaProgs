package SeleniumP;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Flipkartlistprintsearch {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.amazon.in/");

        // Search laptop
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox"))
        );
        searchBox.sendKeys("laptop");
        driver.findElement(By.id("nav-search-submit-button")).click();

        // Wait for first list to appear using your XPath
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='left-pane-results-container']/div/div")
        ));

        // FIRST LOOP
        List<WebElement> storeLaptopList = driver.findElements(
                By.xpath("//div[@class='left-pane-results-container']/div/div")
        );
        System.out.println("First list size: " + storeLaptopList.size());
        for (WebElement laptop : storeLaptopList) {
            System.out.println(laptop.getText());
            if (laptop.getText().equalsIgnoreCase("laptop under 50k")) {
                laptop.click();
                break;
            }
        }

        Thread.sleep(3000);

        // Go back to previous page to use same list
        driver.navigate().back();

        // Wait for list to appear again
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='left-pane-results-container']/div/div")
        ));

        // SECOND LOOP
        List<WebElement> storeLaptopList1 = driver.findElements(
                By.xpath("//div[@class='left-pane-results-container']/div/div")
        );
        System.out.println("Second list size: " + storeLaptopList1.size());
        for (WebElement laptop1 : storeLaptopList1) {
            System.out.println(laptop1.getText());
            if (laptop1.getText().equalsIgnoreCase("laptop bag for man")) {
                laptop1.click();
                break;
            }
        }

        //driver.quit();
    }
}
