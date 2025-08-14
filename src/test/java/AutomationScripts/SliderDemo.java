package AutomationScripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class SliderDemo {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		driver.manage().window().maximize();
		
		Actions act= new Actions(driver);
		
		//Min slider
		
		WebElement min_lider= driver.findElement(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default' and @style='left: 0%;']"));
		
		System.out.println("Default location of the slider:"+ min_lider.getLocation());  //(59, 125)
	      
          act.dragAndDropBy(min_lider, 100, 125).perform();
          
          //Max Slider
          
        WebElement max_slider= driver.findElement(By.xpath("//span[2]"));
        
        System.out.println("Defaul location of slider:"+ max_slider.getLocation()); //(510, 249)
          
        act.dragAndDropBy(max_slider, -100, 249).perform();
          
	}

}
