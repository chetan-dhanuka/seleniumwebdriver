package TestNGPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvidersDemo {
	
	WebDriver driver;
	
	@BeforeClass
	void setup()
	{
		driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@Test(dataProvider="dp")
	void login(String eml, String pwd) throws InterruptedException
	{
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(eml);
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		Thread.sleep(3000);
		boolean status= driver.findElement(By.xpath("//a[normalize-space()='Qafox.com']")).isDisplayed();
		
		if(status==true)
		{
			driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']")).click();
			Assert.assertTrue(status);
		}
		
		else
		{
			Assert.fail();
		}
		
	}
	
	
	@AfterClass
	void close()
	{
		driver.close();
	}

	@DataProvider(name="dp", indices= {0,2})   //will take only first and third data in test method
	Object[][] logindata()
	{
		Object[][] data= {
				            {"abc@gmail.com","test@123"},
				            {"xyz@gmail.com","test@123"},
				            {"Chetan123@gmail.com","test@123"},
				
				
		                 };
		
		return data;
		
	}
	
}
