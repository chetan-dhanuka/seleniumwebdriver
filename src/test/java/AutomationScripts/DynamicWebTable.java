package AutomationScripts;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicWebTable {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		int rows=driver.findElements(By.xpath("//table[@id='productTable']//tbody//tr")).size();
		System.out.println(rows);
		
		int pages= driver.findElements(By.xpath("//ul[@class='pagination']//li")).size();
		System.out.println(pages);
		int count1=0;
		
        
		for(int p=2; p<=pages; p++)
		{
			for(int r=1; r<=rows; r++)
				
			{	WebElement checkbox= driver.findElement(By.xpath("//table[@id='productTable']//tr["+r+"]//input"));
			   Thread.sleep(1000);
		        checkbox.click();
		        count1++;
		        
			}
		    
		   
		     driver.findElement(By.xpath("//ul[@class='pagination']//li/a[text()='"+p+"']")).click();
		   
		    
	}
		System.out.println(count1);
		
		
		
/*		int count =0;
		
		 for (int p = 1; p <= pages; p++) {
			 // Wait for page to load (you can replace with explicit wait)
			 Thread.sleep(1000);
			 
			 // Locate all checkboxes in table with ID 'product'
			 List<WebElement> checkboxes = driver.findElements(By.cssSelector("#productTable input[type='checkbox']"));
			 
			 for (WebElement checkbox : checkboxes) {
			 if (!checkbox.isSelected()) {
			 checkbox.click();
			 Thread.sleep(500);
			 count++;
			 }
			 }
			 
			 // Click the next page number, unless it's the last page
			 if (p < pages) {
			 WebElement pageLink = driver.findElement(By.xpath("//ul[@class='pagination']//li/a[text()='" + (p + 1) + "']"));
			 pageLink.click();
			 }
			 }
		 
		 System.out.println(count);
			 
  */
		
	}

}
