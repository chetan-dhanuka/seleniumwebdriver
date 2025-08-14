package AutomationScripts;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AssignBlazeDemo {

	public static void main(String[] args) {
	
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://blazedemo.com/");
		driver.manage().window().maximize();
		
		WebElement departurecity=driver.findElement(By.xpath("//select[@name='fromPort']"));
		
		Select DepartureCity= new Select(departurecity);
		
		DepartureCity.selectByVisibleText("Boston");
		
	WebElement destination=driver.findElement(By.xpath("//select[@name='toPort']"));
	 
	Select Destination= new Select(destination);
	
	Destination.selectByVisibleText("Berlin");
		
	driver.findElement(By.xpath("//input[@type='submit']")).click();
	
    for(int r=1; r<=6;r++)
    {
    	String price=driver.findElement(By.xpath("//table[@class='table']//tr["+r+"]//td[6]")).getText();
        String P= price;
        
       
    }


	}

}
