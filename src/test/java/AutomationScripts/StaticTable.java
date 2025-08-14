package AutomationScripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTable {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//find number of rows
		int rows= driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		
		System.out.println("Number of rows in table:"+rows);
		
		//find number of columns
		
		int columns=driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
        System.out.println("Number of columns in table:"+columns);
        
        //Read data from specific row & column (eg: row-5 & col-1)
        
     String bookname =driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
         System.out.println(bookname);
         
         //reading all the data
         
         for(int r=2;r<=rows;r++)
         {
        	 for(int c=1;c<=columns;c++)
        	 {
        		String values= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
        				System.out.println(values+"\t");
        	 }
        	 
        	 System.out.println();
         }
         
         
        //Print the books name whose author is Mukesh
        
       /*
         for(int r=2;r<=rows;r++)
         {
        	 String Author= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
        	 if(Author.equals("Mukesh"))
        	 {
        		String Bookname= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
        		 System.out.println(Bookname);
        	 }
         }
         
    */
        
     
         //Find the total price of all the books
         
         int total=0;
         for(int r=2;r<=rows;r++)
         {
        	 String Price= driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
              total=total+Integer.parseInt(Price);
              
	     }
         
         System.out.println("Total price of all the books:"+total);
	}
}
