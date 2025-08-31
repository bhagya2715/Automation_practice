package testClass;

import org.testng.Assert;
import org.testng.annotations.Test;

import jdk.internal.org.jline.utils.Log;
import pageObject.AccountRegPage;
import pageObject.homePage;
import testBase.BaseClass;



public class TC_AccountRegPage extends BaseClass {
	@Test (groups= {"regression","master"})
	public void verify_AccountRegPage()
	{
	try
	{
	homePage hp = new homePage(driver);

	hp.clickMyAccount();
	logger.info("Clicked on my account");
	hp.clickRegister();
	logger.info("Clicked on Register");
	
	AccountRegPage regpage = new AccountRegPage(driver);
	logger.info("providing all the details");
	regpage.setfirstname(randomalphabetic().toUpperCase());
	regpage.setlastname(randomalphabetic().toUpperCase());
	regpage.setemail(randomalphabetic()+"@gmail.com");
	regpage.settelephone(randomnumeric());
	String password = randomalphanumeric();
	regpage.setpassword(password);
	regpage.setconfirmpassword(password);
	regpage.Clicksubscribe();
	regpage.clickcheckbox();
	regpage.clickcontinue();
	logger.info("verifying the confirmation message");
	String confmsg = regpage.getconfirmationmsg();
	if(confmsg.equals("Your Account Has Been Created!"))
	{
		Assert.assertTrue(true);
	}
	else
	{
		logger.error("Test failed");
		logger.debug("debug logs");
		Assert.assertTrue(false);
	} 
	
	}
	catch(Exception e)
	{
		Assert.fail();
	}
	logger.info("Finished executing testcase");
    }
}

