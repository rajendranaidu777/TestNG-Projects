package Com.groupTest;

import org.testng.annotations.Test;

public class SignupPage {
    @Test(priority=0,groups= {"regression"})
	public void signupByEmail() {
		System.out.println("This is signup by email..");
	}
	@Test(priority=1,groups= {"regression"})
	public void signupByTwitter() {
		System.out.println("This is signup by twitter..");
	}
	@Test(priority=2,groups= {"regression"})
	public void signupByInstagram() {
		System.out.println("This is signUp By Instagaram");
	}
}
