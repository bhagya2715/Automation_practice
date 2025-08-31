package testClass;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.homePage;
import pageObject.loginPage;
import testBase.BaseClass;

public class TC_loginPage extends BaseClass {
	@Test (groups= {"sanity","master"})
	public void verify_loginPage()
	{
		try
		{
		homePage hp = new homePage(driver);
		hp.clickMyAccount();
		hp.login();
		logger.info("clicked on login");
		loginPage lp = new loginPage(driver);
		lp.setuserid(prop.getProperty("useridname"));
		logger.info("entered the username");
		lp.setpassword(prop.getProperty("psd"));
		logger.info("entered password");
		lp.click_login();
		Assert.assertTrue(lp.verify_login());
		logger.info("logged in successfully");
	    }
		catch(Exception e)
		{
			Assert.fail();
		}
	
     }
}
