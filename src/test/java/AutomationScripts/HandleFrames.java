package AutomationScripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleFrames {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		//Frame 1
		
	WebElement frame1= driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
	
	driver.switchTo().frame(frame1);
	
	driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Welcome");
	
	driver.switchTo().defaultContent();  //came out of the frame 1
	
		//Frame 2
	
	WebElement frame2= driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
	
	driver.switchTo().frame(frame2);
	
	driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Selenium");
	
	driver.switchTo().defaultContent();
	
	//Frame 3
	
	WebElement frame3= driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
	
	driver.switchTo().frame(frame3);
	
	driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("Java");
	
	//Inner iframe--part of frame 3
	
	driver.switchTo().frame(0);  //switching to frame using Index
	
    driver.findElement(By.xpath("//div[@id='i9']//div[@class='AB7Lab Id5V1']")).click();
    
	
	
	
	
	}

}
