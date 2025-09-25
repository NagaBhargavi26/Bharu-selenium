package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageObjects
{
	@FindBy(xpath="//h1[.='Logged In Successfully']")
	private WebElement Loginsuccessfull;
	
	@FindBy(xpath="//p[.='Congratulations student. You successfully logged in!']")
	private WebElement Congratulations;
	
	@FindBy(xpath="//a[.='Log out']")
     private WebElement logoutBtn;
	
	public HomePageObjects(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	public void Login_successfull()
	{
		System.out.println(Loginsuccessfull.getText());
	}
	
	public void congratulations_login()
	{
		System.out.println(Congratulations.getText());
	}
	public void clickLogout() 
	{
		logoutBtn.click();
	}
}
