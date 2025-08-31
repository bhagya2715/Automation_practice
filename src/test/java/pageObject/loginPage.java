package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;

public class loginPage extends BasePage {
	
	public loginPage(WebDriver driver)
	{
		super(driver);
	
	}
	
	@FindBy(xpath="//input[@name='email']")
	WebElement userid;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement password;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement btn_login;
	
	@FindBy(xpath="(//div[@id='content']//h2)[1]")
	WebElement myAccount;
	
	public void setuserid(String useridname)
	{
		userid.sendKeys(useridname);
	}
	
	public void setpassword(String psd)
	{
		password.sendKeys(psd);
	}
	
	public void click_login()
	{
		btn_login.click();
	}
	
	public boolean verify_login()
	{
		if(myAccount.isDisplayed())
		{
			return true;
		}
		else
			return false;
	}
	

}
