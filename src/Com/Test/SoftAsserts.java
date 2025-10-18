package Com.Test;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAsserts {
	@Test
	public void checksoftassret() {
		System.out.println("testCase 1 Passed....");
		SoftAssert sa= new SoftAssert();
	    sa.assertEquals("Shivayya","Shivayya");
	    sa.assertEquals("String", 123);
	    System.out.println("after testcase asserts.....");
	    sa.assertAll();
	    
	}

}
