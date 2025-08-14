package AutomationScripts;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BoostrapDropdown {

	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://jquery-az.com/boots/demo.php?ex=63.0_2");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//button[@class='multiselect dropdown-toggle btn btn-default']")).click();
		
		// Selecting single option
		
	//	driver.findElement(By.xpath("//input[@value='Java']")).click();
		
		//Capturing all the options and finding the size
		
		List<WebElement>options=driver.findElements(By.xpath("//ul[contains(@class,'multiselect')]//label"));
		
		System.out.println("Number of options:"+options.size());
		
		
		//Printing the options
		
	/*	for(WebElement op:options)	
		{
			System.out.println(op.getText());
		}
	*/
		
		//selecting multiple options
		
		for(WebElement op:options)
		{
			if(op.getText().equals("Java")||op.getText().equals("Python")||op.getText().equals("MySQL"))
			{
			 op.click();
			}
		}
	}

}
