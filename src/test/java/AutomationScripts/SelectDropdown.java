package AutomationScripts;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdown {

	public static void main(String[] args) {
	
        WebDriver driver=new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		 WebElement drpCountryEle=driver.findElement(By.xpath("//select[@id='country']"));
		 
		 Select drpcountry=new Select(drpCountryEle); //create select class to handle dropdown
		 
       //   drpcountry.selectByVisibleText("France");
		//  drpcountry.selectByValue("france");  // need to provide the attribute value
       //   drpcountry.selectByIndex(2);
          
          //capture the count of options 
		    
		  List<WebElement>  options= drpcountry.getOptions();	
		  System.out.println("Number of options in dropdown:"+options.size());
		  
		  //printing the options
		  
		  for(int i=0; i< options.size();i++)
		  {
			  System.out.println(options.get(i).getText());
		  }
		  
	}

}
