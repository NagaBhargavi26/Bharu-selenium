package RunnerScript;

import org.testng.annotations.Test;

import PageObject.HomePageObjects;
import genericscript.Basepage;

public class Testcase02 extends Basepage
{
	@Test
     public void runMyTestcase02()
     {
		 HomePageObjects hp=new HomePageObjects(driver);
    	 hp.Login_successfull();
    	 hp.congratulations_login();
     }
}
