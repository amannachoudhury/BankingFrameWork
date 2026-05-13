package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.Login_Page;

public class Login_Test extends Base_Test
{
	@Test
	public void verifyingLogin() 
	{

		Login_Page lp = new Login_Page(driver);
	
			lp.enterUsername("john");
			lp.enterPassword("demo");
			lp.clickLogin();

			if(lp.isLoginSuccess()==true)
			{
				lp.clickLogout();
				System.out.println("Logout Success");
				Assert.assertTrue(true);
			}
			else
			{
				 String actualError = lp.getErrorMessage();
			     System.out.println("Error: "+actualError);
			     Assert.assertTrue(false);
			} 
	}

}
