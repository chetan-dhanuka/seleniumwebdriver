package TestNGPractice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsDemo {
	
	@Test
	void testTitle()
	{
		String exp_title= "opencart";
		String act_title= "openshot";
		
	if(exp_title.equals(act_title))
		{
			System.out.println("Test passed");
			Assert.assertTrue(false);
		
		}
		else
		{
			System.out.println("Test failed");
			Assert.assertTrue(false);
		}
		

		
		//Assert.assertEquals(exp_title, act_title);
		
	}

}
