import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Automationex {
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
    public void fullSignupLoginDeleteFlow() throws InterruptedException {

        // 1. Verify home page
        String expectedUrl = "https://automationexercise.com/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl, "Home page not visible");

        // 2. Signup / Login
        driver.findElement(By.xpath("//*[text()=' Signup / Login']")).click();

        // 3. Verify 'New User Signup!' visible
        WebElement newUserText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[text()='New User Signup!']")));
        Assert.assertTrue(newUserText.isDisplayed(), "New User Signup not visible");

        // 4. Enter name and email
        driver.findElement(By.xpath("//input[@data-qa='signup-name']")).sendKeys("sapna");
        driver.findElement(By.xpath("//input[@data-qa='signup-email']"))
                .sendKeys("goelsapna546@gmail.com");
        driver.findElement(By.cssSelector("button[data-qa='signup-button']")).click();

        // 5. Verify 'Enter Account Information'
        WebElement accountInfoText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//b[normalize-space()='Enter Account Information']")));
        Assert.assertTrue(accountInfoText.isDisplayed(), "Enter Account Information not visible");

        // 6. Fill details
        driver.findElement(By.id("id_gender2")).click();
        driver.findElement(By.id("password")).sendKeys("Love@4499");

        // 7. DOB
        new Select(driver.findElement(By.xpath("//select[@data-qa='days']"))).selectByVisibleText("23");
        new Select(driver.findElement(By.xpath("//select[@data-qa='months']"))).selectByVisibleText("June");
        new Select(driver.findElement(By.xpath("//select[@data-qa='years']"))).selectByVisibleText("2000");

        // 8. Checkboxes
        driver.findElement(By.id("newsletter")).click();
        driver.findElement(By.id("optin")).click();

        // 9. Address
        driver.findElement(By.id("first_name")).sendKeys("sapna");
        driver.findElement(By.id("last_name")).sendKeys("singh");
        driver.findElement(By.id("company")).sendKeys("sapna testing");
        driver.findElement(By.id("address1")).sendKeys("347 new panchwati");
        driver.findElement(By.id("state")).sendKeys("Uttar Pradesh");
        driver.findElement(By.id("city")).sendKeys("Ghaziabad");
        driver.findElement(By.id("zipcode")).sendKeys("201001");
        driver.findElement(By.id("mobile_number")).sendKeys("9717672663");

        // 10. Create account
        driver.findElement(By.xpath("//button[text()='Create Account']")).click();

        // 11. Verify 'ACCOUNT CREATED!'
        WebElement accountCreatedText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//b[normalize-space()='Account Created!']")));
        Assert.assertTrue(accountCreatedText.isDisplayed(), "Account not created");

        // 12. Click Continue
        driver.findElement(By.xpath("//a[text()='Continue']")).click();

        // 13. Handle potential new tab after Continue
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
        }

        // 14. Wait and verify 'Logged in as sapna'
        WebElement loggedInText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(text(),'Logged in as')]")));
        Assert.assertTrue(loggedInText.getText().toLowerCase().contains("sapna"),
                "Login text not matched");
        System.out.println("PASS: " + loggedInText.getText());

        // 15. Delete account
        driver.findElement(By.xpath("//a[normalize-space()='Delete Account']")).click();

        // 16. Verify 'ACCOUNT DELETED!'
        WebElement accountDeletedText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//b[normalize-space()='Account Deleted!']")));
        Assert.assertTrue(accountDeletedText.isDisplayed(), "Account not deleted");

        // 17. Click Continue
        driver.findElement(By.xpath("//a[normalize-space()='Continue']")).click();
    }

//    @AfterMethod
//    public void tearDown() {
//        if (driver != null) {
//            driver.quit();
        
    }

