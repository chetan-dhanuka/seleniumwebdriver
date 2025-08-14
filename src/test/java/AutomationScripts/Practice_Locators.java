package AutomationScripts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice_Locators {

	public static void main(String[] args) {
	
		WebDriver driver= new ChromeDriver();
		
	    driver.get("https://demoblaze.com/");
	  //  driver.manage().window().maximize();
	    
	//   List<WebElement> headers=driver.findElements(By.className("nav-item"));
	 //  System.out.println("total number of header link:"+ headers.size());
	   
	   driver.findElement(By.linkText("Contact")).click();
	   
	   
		

	}

}
