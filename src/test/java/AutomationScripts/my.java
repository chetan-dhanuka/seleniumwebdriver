package AutomationScripts;

import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class my {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();
		
		List<WebElement> links= driver.findElements(By.tagName("a"));
		System.out.println("Number of links:"+ links.size());
		
		int nobroklink=0;
		for(WebElement linkElement:links)
		{
			String hrefattvalue= linkElement.getAttribute("href");
			 
				URL linkurl= new URL(hrefattvalue);
			    HttpsURLConnection conn=(HttpsURLConnection)linkurl.openConnection();
			    conn.connect();
			    System.out.println("response code is "+conn.getResponseCode());
			 
			    if(conn.getResponseCode()>=400)
			    {
			    	System.out.println(hrefattvalue+"----broken link");
			    	nobroklink++;
			    }
			    else
			    {
			    	System.out.println(hrefattvalue+"----not broken link");
			    }
			  
			 
			}
		}
	}


