package AutomationScripts;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerAssign {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://dummy-tickets.com/");
		driver.manage().window().maximize();

		driver.findElement(By.xpath("//input[@data-gtm-form-interact-field-id='0']")).sendKeys("Dub");
		
		List<WebElement> list= driver.findElements(By.xpath("//ul[@class='suggestions-list']//p"));
		System.out.println(list.size());
		
		for(int i=0;i<list.size();i++)
		{
			System.out.println(list.get(i).getText());
			if(list.get(i).getText().equals("Dubai International Airport"))
			{
				list.get(i).click();
				break;
			}
		}
	}

}
