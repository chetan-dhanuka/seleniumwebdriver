package AutomationScripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
		//locator-name
		
		driver.findElement(By.name("user-name")).sendKeys("standard_user");
		
		// locator-id 
	    driver.findElement(By.id("password")).sendKeys("secret_sauce");
		
		driver.findElement(By.id("login-button")).click();
		
		// Linktext & PartialLinkText
		
	      //  driver.findElement(By.linkText("Sauce Labs Backpack")).click(); // a href means linktext
		// driver.findElement(By.partialLinkText("Backpack")).click(); 
		
		
		// ClassName locator
		
	   //List<WebElement> footerLinks=driver.findElements(By.className("social"));
	   
	   //System.out.println("total number of footer links:"+footerLinks.size());
	   
	   // tagname
	   
	  List<WebElement> links=driver.findElements(By.tagName("a"));
	 System.out.println("total number of links:"+links.size());
	   
	   List<WebElement> images= driver.findElements(By.tagName("img"));
	   System.out.println("total number of images:"+images.size());
	 
	}

}
