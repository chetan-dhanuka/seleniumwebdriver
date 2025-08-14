package AutomationScripts;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import jdk.javadoc.internal.doclets.formats.html.markup.Links;

public class PracticeAssign {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']")).sendKeys("Selenium");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		List<WebElement> links= driver.findElements(By.xpath("//div[@id='wikipedia-search-result-link']"));
		 System.out.println("Count of links:"+ links.size());
		 
	
		driver.findElement(By.xpath("//a[normalize-space()='Selenium']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Selenium in biology']")).click();
		
		Set<String> windowsId= driver.getWindowHandles();
		
		for (String winid: windowsId)
		{
			String url= driver.switchTo().window(winid).getCurrentUrl();
			System.out.println(url);
		}
		
		
		
		
		
		
}

}
