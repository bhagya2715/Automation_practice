package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class homePage extends BasePage {

	public homePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//span[contains(text(),'My Account')]")
	WebElement MyAccount;
	
	@FindBy(xpath="//li[@class=\"dropdown open\"]//a[contains(text(),'Register')]")
	WebElement Register;
	
	@FindBy(xpath="//a[contains(text(),'Login')]")
	WebElement login;
	
	public void clickMyAccount()
	{
		MyAccount.click();
	}
	
	public void clickRegister()
	{
		Register.click();
	}
	
	public void login()
	{
		login.click();
	}

	
}
