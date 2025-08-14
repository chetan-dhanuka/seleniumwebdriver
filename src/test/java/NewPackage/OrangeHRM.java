package NewPackage;

import java.time.Duration;

import org.openqa.selenium.By;

//1. open app
//2. Check logo
//3. login app
//4. close app

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(NewPackage.MyListener.class)
public class OrangeHRM {
	
	WebDriver driver;
	
	@Test(priority=1)
	void openapp()
	{
		driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
	}
	
	@Test(priority=2)
	void logocheck() throws InterruptedException
	{
		Thread.sleep(3000);
		boolean status= driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		System.out.println("Logo is present:"+status);
		Assert.assertTrue(false);
	}
     
	@Test(priority=3, dependsOnMethods="logocheck")
	void login()
	{
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
	}
	
	@Test(priority=4)
	void closeapp()
	{
		driver.quit();
	}
}
