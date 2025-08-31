package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{
	public MyAccountPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//h2[contains(text(),'My Account')]")
	WebElement msgHeading;
	
	@FindBy(xpath="(//a[text()='Logout'])[1]")
	WebElement logout;
	
	@FindBy(xpath="//a[@title='My Account']")
	WebElement myAccount1;
	
	public boolean isMyAccountPageExists()
	{
		try
		{
			return(msgHeading.isDisplayed());
		}
		catch(Exception e)
		{
			return false;
		}
	}
	
	public void click_logout()
	{
		logout.click();
	}
	
	public void click_myAccount()
	{
		myAccount1.click();
	}

}
