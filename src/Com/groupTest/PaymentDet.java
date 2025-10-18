package Com.groupTest;

import org.testng.annotations.Test;

public class PaymentDet {
	@Test(priority=1,groups= {"sanity","regression","function"})
	public void payByRupees() {
		System.out.println("Payment by rupees");
	}
	@Test(priority=2,groups= {"sanity","regression","function"})
	public void payByDollars() {
		System.out.println("Payment By Dollars");
	}

}
