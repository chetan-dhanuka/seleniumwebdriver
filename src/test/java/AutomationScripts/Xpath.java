package AutomationScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
public class Xpath {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		 driver.get("https://demo.nopcommerce.com/");
		 driver.manage().window().maximize();
		
	//	 String windowId= driver.getWindowHandle();
	//	 System.out.println("Windows ID:" + windowId);
		 
		 //Xpath with Single Attribute
		 
		// driver.findElement(By.xpath("//input[@placeholder=\"Search store\"]")).sendKeys("TShirt");
		 
		 //Xpath with Multiple Attribute
		 
		//  driver.findElement(By.xpath("//input[@id=\"small-searchterms\"][@placeholder=\"Search store\"]")).sendKeys("TShirt");
		 
         // Xpath with and or operator
		 
		// driver.findElement(By.xpath("//input[@id=\"small-searchterms\" and @placeholder=\"Search store\"]")).sendKeys("TShirt");
		// driver.findElement(By.xpath("//input[@id=\"small-searchterms\" or @placeholder=\"random\"]")).sendKeys("TShirt");
		
		 
		 // Xpath with Inner Text- text()
		 
	//	 driver.findElement(By.xpath("//a[text()= 'Log in']")).click();
		 
		boolean displaystatus= driver.findElement(By.xpath("//h1[text()=\"Welcome, Please Sign In!\"]")).isDisplayed();
		 
		 System.out.println(displaystatus);
		 
		String value= driver.findElement(By.xpath("//h1[text()=\"Welcome, Please Sign In!\"]")).getText();
		
		System.out.println(value);
	}

}
