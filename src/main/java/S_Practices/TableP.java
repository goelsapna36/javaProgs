package S_Practices;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableP {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//td[text()='Ola']/following-sibling::td[3]
		
		 //A particular text can appear in any cell within a web table. How would you locate it dynamically?
		
		// qustions solve 4. Write an XPath expression to locate a specific cell in a web table based on the value of a neighboring cell.
		WebDriver driver = new ChromeDriver();   // browser yahin open
        driver.manage().window().maximize();
        driver.get("https://seleniumpractise.blogspot.com/2021/08/webtable-in-html.html");
        driver.findElement(By.xpath("//td[text()='Ola']/following-sibling::td[3]")).click();
        
        Thread .sleep(2000);
        driver.navigate().back();
        // Locate the cell
        WebElement cell = driver.findElement(By.xpath("//table//td[text()='Bangalore']"));

        // Grab the text
        String cellText = cell.getText();

        // Print it
        System.out.println(cellText);


	}

}
