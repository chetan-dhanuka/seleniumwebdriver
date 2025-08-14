package AutomationScripts;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingCheckBoxes {

	public static void main(String[] args) throws InterruptedException {
         WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//Selecting Specific checkbox
		
	//	driver.findElement(By.xpath("//input[@id='sunday']")).click();
		
		//Selecting all checkboxes
		
		List<WebElement> checkboxes= driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		
	/*	for(WebElement CheckBox: checkboxes)
		{
			CheckBox.click();
		}
		*/
		
		//Select last 3 checkboxes
		
	/*	for(int i=4;i<checkboxes.size();i++)
		{
			checkboxes.get(i).click();
		}
		
	*/
		//unselect the checkboxes if they are selected
		
		for(int i=0;i<3;i++)
		{
			checkboxes.get(i).click();
		}
		
		Thread.sleep(5000);
		
		for(int i=0;i<checkboxes.size();i++)
		{
			if(checkboxes.get(i).isSelected())
			{
				checkboxes.get(i).click();
			}
		}
		
		
	}

}
