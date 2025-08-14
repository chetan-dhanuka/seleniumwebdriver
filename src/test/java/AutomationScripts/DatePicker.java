package AutomationScripts;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		
		//Switch to frame
		
		driver.switchTo().frame(0);
		
		//Method 1 : Using sendKeys
		
//		driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("06/05/2025");
		
		//Method 2: Using datepicker
		
		String year= "2025";
		String month= "August";
		String day="20";
		
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		
		//Select month & Year
		
		while(true)
		{
			String currentmonth= driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String currentyear= driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			
			if(currentmonth.equals(month) && currentyear.equals(year))
			{
				break;
			}
			
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
			
		}
				
		
		//Select date
		
		List<WebElement> allDates= driver.findElements(By.xpath("//div[@id='ui-datepicker-div']//tbody//tr//td//a"));
		
			for(WebElement dt:allDates)
			{
				if(dt.getText().equals(day))
				{
					dt.click();
					break;
				}
					
			}

	}

}
