package AutomationScripts;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class FirstTestCase {

	public static void main(String[] args) {
		
		//1) launch the chrome browser
		
		//ChromeDriver driver=new ChromeDriver();
		WebDriver driver=new ChromeDriver();
		
		//2) open URL: https://www.saucedemo.com/
		
		 	driver.get("https://www.saucedemo.com/");
		 	
		//3) validate the title should be "Swag Labs"
		 	
		 	String act_title= driver.getTitle();
		 	
		 	if(act_title.equals("Swag Labs"))
		 	{
		 		System.out.println("Test Passed");
		 	}
		 	else
		 	{
		 		System.out.println("Test Failed");
		 	}
		
		// 4) close browser
		 	
		 	driver.close();
		 	//driver.quit();
		 	
		
		
	}

}
