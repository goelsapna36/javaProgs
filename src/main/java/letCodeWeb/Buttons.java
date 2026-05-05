package letCodeWeb;
import org.openqa.selenium.Dimension;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Buttons {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://letcode.in/button");
        //Thread.sleep(2000);

        WebElement goHomeBtn = driver.findElement(By.id("home"));
        System.out.println("Button Text: " + goHomeBtn.getText());
        goHomeBtn.click();
        
        driver.navigate().back();
        Thread.sleep(2000);
        
        WebElement location = driver.findElement(By.id("position"));
        Point point= location.getLocation();
        System.out.println("Get X location"+point.getX());
        System.out.println("Get y location"+point.getY());
        
        //getccs
        WebElement colorbtn= driver.findElement(By.id("color"));
        String color= colorbtn.getCssValue("background-color");
        System.out.println("color :" +color);
        //property
        WebElement sizebtn= driver.findElement(By.id("property"));
        Dimension size = sizebtn.getSize();
        System.out.println("Highth :" +size.getHeight());
        System.out.println("wirdth :" +size.getWidth());
        
        WebElement isDisabledBtn = driver.findElement(By.id("isDisabled"));
        System.out.println("disabale :"+isDisabledBtn.isEnabled());
        
        
        //driver.quit();
    }
}
