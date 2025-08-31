package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegPage extends BasePage {
	
	public AccountRegPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement txtfirstname;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txtlastname;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txtemail;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement txttelephone;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txtpassword;
	
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement txtconfirmpassword;
	
	@FindBy(xpath="(//input[@type='radio'])[2]")
	WebElement subscribe;
	
	@FindBy(xpath="//input[@type='checkbox']")
	WebElement checkbox;
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement clkcontinue;
	
	@FindBy(xpath="//div[@id='content']//h1")
	WebElement confirmationmsg;
	
	public void setfirstname(String firstname)
	{
		txtfirstname.sendKeys(firstname);
	}
	
	public void setlastname(String lastname)
	{
		txtlastname.sendKeys(lastname);
	}
	
	public void setemail(String email)
	{
		txtemail.sendKeys(email);
	}
	
	public void settelephone(String number)
	{
		txttelephone.sendKeys(number);
	}
	
	public void setpassword(String psd)
	{
		txtpassword.sendKeys(psd);
	}
	
	public void setconfirmpassword(String psd)
	{
		txtconfirmpassword.sendKeys(psd);
	}
	
	public void Clicksubscribe()
	{
		subscribe.click();
	}
	
	public void clickcheckbox()
	{
		checkbox.click();
	}
	
	public void clickcontinue()
	{
		clkcontinue.click();
	}
	
	public String getconfirmationmsg()
	{
		try
		{
			return(confirmationmsg.getText());
		}
		catch(Exception e)
		{
			return(e.getMessage());
		}
	}

}
