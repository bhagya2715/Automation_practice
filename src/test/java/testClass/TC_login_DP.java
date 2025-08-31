package testClass;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.MyAccountPage;
import pageObject.homePage;
import pageObject.loginPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC_login_DP extends BaseClass{
	@Test(dataProvider = "logindata" , dataProviderClass=DataProviders.class,groups= "dataprovider")
	public void verify_loginPage(String username,String passkey,String result)
	{
		try
		{
		homePage hp = new homePage(driver);
		hp.clickMyAccount();
		hp.login();
		logger.info("clicked on login");
		loginPage lp = new loginPage(driver);
		lp.setuserid(username);
		logger.info("entered the username");
		lp.setpassword(passkey);
		logger.info("entered password");
		lp.click_login();
		MyAccountPage mp = new MyAccountPage(driver);
		boolean targetpage = mp.isMyAccountPageExists();
		if(result.equalsIgnoreCase("valid"))
		{
			if(targetpage==true)
			{
				mp.click_myAccount();
				mp.click_logout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		
		if(result.equalsIgnoreCase("invalid"))
		{
			if(targetpage==true)
			{
				mp.click_myAccount();
				mp.click_logout();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
		
		}
		catch(Exception e)
		{
			Assert.fail();
		}

     }
}
