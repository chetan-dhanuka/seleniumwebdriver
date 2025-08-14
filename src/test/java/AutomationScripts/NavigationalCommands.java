package AutomationScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class NavigationalCommands {

	public static void main(String[] args) {
		 
		WebDriver driver=new ChromeDriver();
	//	driver.get("https://demo.nopcommerce.com/"); // can accepts the URL in string format only
		driver.navigate().to("https://demo.nopcommerce.com/"); //can accepts the URL in string and object format
		driver.navigate().to("https://www.orangehrm.com/");
		
		driver.navigate().back();
		
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().refresh();
		
		
	
		

	}

}
