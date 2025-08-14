package AutomationScripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) {
WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
	/*	
		//Single file upload
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("C:\\Users\\12263\\Downloads\\ESB- Cab Booking (22).pdf");
		
		//validation of file
		if(driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText().equals("ESB- Cab Booking (22).pdf"))
		{
			System.out.println("File is successfully uploaded");
		}
		else
		{
		    System.out.println("File upload failed");
		}
   */
		
		//Multiple file upload
		String file1= "C:\\Users\\12263\\Downloads\\ESB- Cab Booking (21).pdf";
		String file2= "C:\\Users\\12263\\Downloads\\ESB- Cab Booking (22).pdf";
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1+"\n"+file2);
		
		//validation of number of file
		
		int number= driver.findElements(By.xpath("//ul[@id='fileList']//li")).size();
		
		if(number==2)
		{
			System.out.println("File are uploaded");
		}
		else
		{
			System.out.println("Incorrect files are uploaded");
		}
		
		//validations for file names
		
		if(driver.findElement(By.xpath("//ul[@id='fileList']//li[1]")).getText().equals("ESB- Cab Booking (21).pdf") &&
				driver.findElement(By.xpath("//ul[@id='fileList']//li[2]")).getText().equals("ESB- Cab Booking (22).pdf")	)
			
		{
			System.out.println("Files names are correct");
		}
		else
		{
			System.out.println("Incorrect file name");
		}
	}

}
