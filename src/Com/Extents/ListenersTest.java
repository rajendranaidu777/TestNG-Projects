package Com.Extents;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ListenersTest {
	@Test(priority=1)
	public void test1() {
		System.out.println("This is Test1..");
	}
	@Test(priority=2)
	public void test2() {
		System.out.println("This is Test2..");
		Assert.assertTrue(false);
	}
	@Test(priority=3,dependsOnMethods="test2")
    public void test3() {
    	System.out.println("This is Test3..");
    	
    }
    @Test(priority=4)
    public void test4() {
    	System.out.println("This is Test4..");
    }
   
	
	

}
