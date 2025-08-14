package AutomationScripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseAction {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		WebElement computer= driver.findElement(By.xpath("//a[normalize-space()='Computers']"));
		WebElement notebooks= driver.findElement(By.xpath("//a[normalize-space()='Notebooks']"));
		
		Actions act= new Actions(driver);
		  
		//mouse hover and click
		act.moveToElement(computer).moveToElement(notebooks).click().build().perform();
		
		

	}

}
