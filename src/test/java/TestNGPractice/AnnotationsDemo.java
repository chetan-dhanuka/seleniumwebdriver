package TestNGPractice;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

//  1. login
//  2. search
//  3. logout
//  4. login
//  5. adv search
//  6. logout

public class AnnotationsDemo {
	
	@BeforeMethod
    void login()
    {
    	System.out.println("This is login");
    }
    
    @Test(priority=1)
    void search()
    {
    	System.out.println("This is search");
    }
    
    @Test(priority=2)
    void advsearch()
    {
    	System.out.println("This is advance search");
    }
    
    @AfterMethod
    void logout()
    {
    	System.out.println("This is logout");
    }
}

