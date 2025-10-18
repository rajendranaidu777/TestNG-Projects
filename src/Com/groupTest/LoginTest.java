package Com.groupTest;

import org.testng.annotations.Test;

public class LoginTest {
	@Test(priority=0,groups= {"sanity"})
	public void  loginByFacebook() {
		System.out.println("This is loginby facebook");
	}
	@Test(priority=1,groups= {"sanity"})
	public void loginByTwitter() {
		System.out.println("This is login by Twitter");
	}
	@Test(priority=2,groups= {"sanity"})
	public void loginByInstagtam() {
		System.out.println("This is login by instagram");
	}

}
