package Pom;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


// With PageFactory

public class LoginPage2 {
	
	WebDriver driver;
	
	//constructor
	
	LoginPage2(WebDriver driver){
		
		this.driver= driver;
		PageFactory.initElements(driver, this);
		
	}

	//locators
	
	

  @FindBy(xpath="//input[@placeholder='Username']")
  WebElement txt_username_loc;
  
  
  @FindBy(xpath="//input[@placeholder='Password']")
  WebElement txt_Password_loc;
  
  @FindBy(xpath="//button[normalize-space()='Login']")
  WebElement butn_login_loc;
    
    //Actions Methods
    
    public void setUsername(String user)
    {
    	txt_username_loc.sendKeys(user);
    }
    
    public void setPassword(String pwd)
    {
    	txt_Password_loc.sendKeys(pwd);
    }
    
    public void clickLogin()
    {
    	butn_login_loc.click();
    }
}

