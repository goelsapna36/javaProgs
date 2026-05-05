import java.time.Duration;

import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class complateautomations {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		//enter your name
		driver.findElement(By.id("name")).sendKeys("sapna singh");
		//enter your email
		driver.findElement(By.id("email")).sendKeys("goelspana324@gmail.com");
		//enter your number
		driver.findElement(By.id("name")).sendKeys("9717679752");
		//enter your address
		driver.findElement(By.id("textarea")).sendKeys("237 new panchwati ghaziabad");
		//click on femail
		driver.findElement(By.id("female")).click();
		//select all days
		List<WebElement> days= driver.findElements(By.xpath("//div[@class='form-group']//input[@type='checkbox']"));
		for(WebElement day:days) {
			if(!day.isSelected()) {
				day.click();
			}
		}
		System.out.println("All days selected successfully");
		//selectcuntry
	   WebElement contry = driver.findElement(By.id("country"));
		Select select=new Select(contry);
		select.selectByVisibleText("India");
		//select colour
		WebElement colour =driver.findElement(By.id("colors"));
		Select s1=new Select(colour);
		System.out.println(s1.isMultiple());
		s1.selectByVisibleText("Red");
		s1.selectByVisibleText("Green");
		s1.selectByVisibleText("Blue");
		 System.out.println("colour is selected");
		 //select animals
		 WebElement animal = driver.findElement(By.id("animals"));
		 Select s2 = new Select(animal);
		System.out.println("is the maltiple select"+ s2.isMultiple());
		driver.findElement(By.id("datepicker")).click();
//select date 
		while (true) {

		    String month = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();

		    String year = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();

		    if (month.equals("March") && year.equals("2026")) {
		        break;
		    }
		    driver.findElement(By.xpath("//a[@title='Next']")).click();
		}

		// Select date
		driver.findElement(By.xpath("//a[text()='26']")).click();

		//secondcoloum date select
		//select date colum
		
		driver.findElement(By.id("txtDate")).click();
		
		while(true) {
			//select moth
			String month1=driver.findElement(By.xpath("//option[text()='Jan']")).getText();
			String year=driver.findElement(By.xpath("//option[text()='2026']")).getText();
			if(month1.equals("Jan")&& year.equals("2026")) {
				break;
			}
			driver.findElement(By.xpath("//a[@title='Next']")).click();
			// Select date
		}
			driver.findElement(By.xpath("//a[text()='26']")).click();
			
			WebElement startDate = driver.findElement(By.id("start-date"));
			startDate.sendKeys("2026-02-04");

			WebElement endDate = driver.findElement(By.id("end-date"));
			endDate.sendKeys("2026-03-26");
			driver.findElement(By.xpath("//button[@onclick='calculateRange()']")).click();
		// select and upload file
			driver.findElement(By.id("singleFileInput")).sendKeys("C:\\Users\\Sapna\\Downloads\\column_wise_mixed_template (1).csv");
			driver.findElement(By.xpath("//button[text()='Upload Single File']")).click();
			
		//maltiple
			//multiple file upload
			WebElement upload = driver.findElement(By.id("multipleFilesInput"));

			String file1 ="C:\\Users\\Sapna\\Downloads\\column_wise_mixed_template (1).csv";
			String file2 ="C:\\Users\\Sapna\\Downloads\\column_wise_mixed_template (1).csv";

			upload.sendKeys(file1 + "\n" + file2);
			
			//table[@name='BookTable']//td[2]
			
			// ceck selenium visible or not
			WebElement rowselenium=driver.findElement(By.xpath("//td[text()='Learn Selenium']"));
			System.out.println("Book display"+rowselenium.isDisplayed());
			//Verify author of a specific book
			
			WebElement author = driver.findElement(By.xpath("//td[text()='Mukesh']/preceding-sibling::td[1]")); // Replace XPath
           System.out.println("Author of 'Learn Selenium': " + author.getText());
           //verify price of the book
           WebElement price=driver.findElement(By.xpath("//td[text()='Master In JS']/following-sibling::td[3]"));
           System.out.println("Bokk price :"+price.getText());
           // 5️⃣ Count how many books by an author
           int mukeshBooks = driver.findElements(By.xpath("//td[text()='Mukesh']")).size(); // Replace XPath
           System.out.println("Number of books by Mukesh: " + mukeshBooks);
           
        // Get all columns in header
           List<WebElement> columns = driver.findElements(By.xpath("//table[@name='BookTable']/thead/tr/th"));
           System.out.println("Number of columns: " + columns.size());
           
           //print all book naame
           List<WebElement> booknameall=driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr/td[1]"));
          for(WebElement cell:booknameall) {
        	  System.out.println("all book nae"+ cell.getText());
        	 
          }
          int sum = 0;
          List<WebElement> allprice = driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr/td[4]"));

          for (WebElement price1 : allprice) {
              String resultprice = price1.getText();
              System.out.println("all book nae: " + resultprice);

              // Convert string to int (removing any symbols like ₹ or $)
              int price11 = Integer.parseInt(resultprice.replaceAll("[^0-9]", ""));
              sum += price11;
          }

          System.out.println("Total sum of prices: " + sum);
          
          WebElement chromeCell = driver.findElement(By.xpath("//td[text()='Chrome']"));
          System.out.println("Found cell: " + chromeCell.getText());

         //pgs select
          JavascriptExecutor js = (JavascriptExecutor) driver;

       // Scroll down by 300 pixels
            js.executeScript("window.scrollBy(0, 300);");
          List<WebElement> pages = driver.findElements(By.xpath("//ul[@id='pagination']/li/a"));

        		pages.get(pages.size() - 1).click();
        		driver.findElement(By.xpath("//table[@id='productTable']//td[4]")).click();

        		driver.findElement(By.xpath("//tbody/tr[2]/td[4]/input[1]"));
        		
        		//enter text
        		driver.findElement(By.id("input1")).sendKeys("hello");
        		driver.findElement(By.id("btn1")).click();
        		
        		driver.findElement(By.id("input2")).sendKeys("hello");
        		driver.findElement(By.id("btn1")).click();
        		driver.findElement(By.id("input3")).sendKeys("hello");
        		driver.findElement(By.id("btn1")).click();
        		
        		
        		// verify the links
       
        		List<WebElement> footer = driver.findElements(By.xpath("//div[@class='widget PageList']//a"));

        		for(WebElement link : footer){
        		    System.out.println("thst is linkes for fotter :" +link.getText());
        		}
        		
        		Thread.sleep(2000);
        		js.executeScript("window.scrollTo(0, 0);");
        		
        		driver.findElement(By.id("Wikipedia1_wikipedia-search-input")).sendKeys("sapna");
        		driver.findElement(By.xpath("//input[@type='submit']")).click();
        		
        		// handle dynamic button
        		WebElement button = driver.findElement(By.xpath("//button[text()='START']"));
        		System.out.println(button.isEnabled());
        		System.out.println(button.isDisplayed());
        		
        		String before = button.getText();
        		button.click();

        		Thread.sleep(3000);

        		String after = driver.findElement(By.xpath("//button")).getText();
        		System.out.println(before + " -> " + after);
        		// handle alert
        		
        		WebElement popup = driver.findElement(By.id("alertBtn"));
        		popup.click();
        		
        		Alert alert = driver.switchTo().alert();        // get alert object
        		alert.accept();   
        		// OK button
        		
        		driver.findElement(By.id("confirmBtn")).click();
        		alert.accept();
        		Thread.sleep(2000);
        		
        		driver.findElement(By.id("promptBtn")).click();
        		alert.sendKeys("sapna");
        		alert.accept();
        		
        		// Capture result message after alert close
        		WebElement result = driver.findElement(By.id("demo"));   // result message element

        		System.out.println(result.getText());
        		
        		//windrow handle
        		
        		WebElement newTab=driver.findElement(By.xpath("//button[text()='New Tab']"));
        		JavascriptExecutor js1 = (JavascriptExecutor)driver;
        		js1.executeScript("arguments[0].scrollIntoView(true);",newTab);
        		Thread.sleep(2000);
        		newTab.click();
        		
        		Set<String> windows = driver.getWindowHandles();
        		System.out.println(windows);
        		
        		Iterator<String> pc=windows.iterator();
        		String parent=pc.next();
        		String child=pc.next();
        		driver.switchTo().window(child);
        		WebElement text=driver.findElement(By.xpath("//div[@class='titlewrapper']//h1"));
        		System.out.println(text.getText());
        		driver.close();
        		driver.switchTo().window(parent);
        		System.out.println("this is perent window");
        		
        		
        		//window popup 
        		
        		WebElement secondTab=driver.findElement(By.id("PopUp"));
        		js1.executeScript("arguments[0].scrollIntoView(true);",secondTab);
        		Thread.sleep(2000);
        		secondTab.click();
        		
        		Set<String>windows1=driver.getWindowHandles();
        		System.out.println(windows1);
        		
        		Iterator<String>pc1=windows1.iterator();
        		String p1=pc1.next();
        		String cl2=pc1.next();
        		driver.switchTo().window(cl2);
        		driver.close();
        		driver.switchTo().window(p1);
        		System.out.println("main window back");
        		
        		
        		// mouse hover things using action class
        		WebElement mhouver=driver.findElement(By.xpath("//button[text()='Point Me']"));
        		Actions action=new Actions(driver);
        		action.moveToElement(mhouver).perform();
        		driver.findElement(By.xpath("//a[text()='Mobiles']")).click();
        		
        		//double click
        		// copy text button locate
        		WebElement button1 = driver.findElement(By.xpath("//button[text()='Copy Text']"));

        		Actions action1 = new Actions(driver);

        		// double click on button
        		action1.doubleClick(button1).perform();

        		// field2 ka value read karo
        		String text1 = driver.findElement(By.id("field2")).getAttribute("value");

        		System.out.println(text1);
        		
        		//drong n drop
        		WebElement draggble=driver.findElement(By.id("draggable"));
        		WebElement dropble=driver.findElement(By.id("droppable"));
        		
        		Actions drop = new Actions(driver);
        		drop.dragAndDrop(draggble, dropble).perform();

        		


        		//driver.quit();
        		
        		
        		
        		
        		

        		
        		//driver.quit();
	}
}