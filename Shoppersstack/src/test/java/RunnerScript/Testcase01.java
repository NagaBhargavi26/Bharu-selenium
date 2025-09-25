package RunnerScript;


import org.testng.annotations.Test;

import genericscript.Basepage;



public class Testcase01 extends Basepage
{
	@Test
     public void runMyTestcase()
     {
    	
		 System.out.println(driver.getTitle());
    	 System.out.println(driver.getCurrentUrl());
     }
}
