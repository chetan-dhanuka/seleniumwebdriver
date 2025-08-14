package Pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

//Without PageFactory

public class LoginPage {
	
	WebDriver driver;
	
	//constructor
	
	LoginPage(WebDriver driver){
		
		this.driver= driver;
		
	}

	//locators
	

    By txt_username_loc= By.xpath("//input[@placeholder='Username']");
    By txt_Password_loc= By.xpath("//input[@placeholder='Password']");
    By butn_login_loc= By.xpath("//button[normalize-space()='Login']");
    
    //Actions Methods
    
    public void setUsername(String user)
    {
    	driver.findElement(txt_username_loc).sendKeys(user);
    }
    
    public void setPassword(String pwd)
    {
    	driver.findElement(txt_Password_loc).sendKeys(pwd);
    }
    
    public void clickLogin()
    {
    	driver.findElement(butn_login_loc).click();
    }
}

