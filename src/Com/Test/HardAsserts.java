package Com.Test;


import org.testng.Assert;
import org.testng.annotations.Test;

import Com.Base.Base_Class;

public class HardAsserts extends Base_Class {
@Test
public void launchLogin() {
	//browserLaunch("Chrome");
	//get("https://www.redbus.in/");
	//gettingTitle();
	String exp_Title="redBus";
	String current_Title="Bus Booking Online and Train Tickets at Lowest Price - redBus";

//use hars assert
	
	System.out.println("TestCase1");
	System.out.println("TestCase2");
	
	//Assert.assertEquals(current_Title, exp_Title);
	//Assert.assertTrue(true, "its false");
	//Assert.assertNotEquals(current_Title, exp_Title);
	//Assert.assertEquals("NTR", "Tejaswin");
	Assert.assertEquals(1,1);
    
	System.out.println("Testcase3");
	System.out.println("Testcase4");
	
}
}
