package AutomationScripts;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v132.filesystem.model.File;
import org.openqa.selenium.TakesScreenshot;

public class Screenshot {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//full page screenshot
	/*	
		TakesScreenshot ts=(TakesScreenshot)driver;
		java.io.File sourcefile= ts.getScreenshotAs(OutputType.FILE);
		File taregetfile=new File(C:\Users\12263\eclipse-workspace\seleniumwebdriver\src\test\java\AutomationScripts\Screenshot.java\\fullpage.png);
		sourcefile.renameTo(targetfile);
	*/	
		//capture screenshot of specific section
		
		WebElement featureproduct= driver.findElement(By.xpath("//div[@class='product-grid home-page-product-grid']"));
		File Sourcefile= featureproduct.getScreenshotAs(OutputType.FILE);
		File taregetfile=new File(C:\Users\12263\eclipse-workspace\seleniumwebdriver\src\test\java\AutomationScripts\Screenshot.java\\feature.png);
		sourcefile.renameTo(targetfile);
		
	}
	

}
