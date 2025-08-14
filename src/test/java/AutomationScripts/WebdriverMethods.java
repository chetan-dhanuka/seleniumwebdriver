package AutomationScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
public class WebdriverMethods {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		 driver.get("https://demo.nopcommerce.com/register?returnUrl=%2F");
		 driver.manage().window().maximize();
		 
		 
		 // IsEnabled method
 //   boolean	status= driver.findElement(By.xpath("//input[@id='FirstName']")).isEnabled();
//	 System.out.println("First name is enabled:"+ status);
		 
	 
	 // isSelected method
	 
	WebElement Male_rd= driver.findElement(By.xpath("//input[@id='gender-male']"));
	WebElement Female_rd= driver.findElement(By.xpath("//input[@id='gender-female']"));
	 
	System.out.println("Before selection.....");
	 System.out.println("Status of Male Rd:"+ Male_rd.isSelected());
	 System.out.println("Status of Female Rd:"+ Female_rd.isSelected());
	 
	 System.out.println("After selection of Male RD.....");
	 
	 Male_rd.click();
	 System.out.println("Status of Male Rd:"+ Male_rd.isSelected());
	 
	 
	 
	 
	 
	}

}
