package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageObject 
{
	@FindBy(id="username")
      private WebElement usnTF;
	
	@FindBy(id="password")
    private WebElement pwdTF;
	
	@FindBy(id="submit")
    private WebElement loginBtn;
	
	public LoginPageObject(WebDriver driver)
	{
		PageFactory.initElements(driver,this );
	}
	public void enterusn(String usn)
	{
		usnTF.sendKeys(usn);
	}
	public void enterpwd(String pwd)
	{
		pwdTF.sendKeys(pwd);
	}
	public void clicklogin()
	{
		loginBtn.click();
	}
}
