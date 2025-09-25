package genericscript;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import PageObject.HomePageObjects;
import PageObject.LoginPageObject;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Basepage
{
	public WebDriver driver;
	
	@Parameters("BrowserName")
	@BeforeClass
       public void launchbrowser(String BrowserName)
       {
		if(BrowserName.equals("chrome"))
		{
    	   WebDriverManager.chromedriver().setup();
    	    driver = new ChromeDriver();
       }
		else if(BrowserName.equals("firefox"))
		{
			WebDriverManager.firefoxdriver().setup();
			driver=new FirefoxDriver();
		}
		}
	@BeforeMethod
       public void launchApplication()
       {
    	   driver.navigate().to("https://practicetestautomation.com/practice-test-login/");
    	   login();
       }
       public void login()
       {
    	   LoginPageObject lp= new LoginPageObject(driver);
    	   lp.enterusn("student");
    	   lp.enterpwd("Password123");
    	   lp.clicklogin();
       }
       @AfterMethod
       public void logout()
       {
    	   driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
    	   HomePageObjects hp=new HomePageObjects(driver);
    	   
    	   hp.clickLogout();
       }
       @AfterClass
       public void closeBrowser()
       {
    	   driver.quit();
       }
	
}
