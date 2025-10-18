package Com.Test;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

import Com.Base.Base_Class;
import Com.Pom.LoginPage;

public class DependencyTest extends Base_Class{

	@Test
	public void browserlaunch() {
		System.out.println("Launching browser");
		browserLaunch("Chrome");
	}
	
	@Test(dependsOnMethods="browserlaunch")
	public void openapp() {
		System.out.println("open app");
		LoginPage lp=new LoginPage();
		get("https://adactinhotelapp.com/");
	}
	
	@Test(dependsOnMethods="openapp")
	public void loginpage() {
		System.out.println("login the page");
		LoginPage lp=new LoginPage();
		passvalues(lp.getusername(),"engineeringcollege");
		passvalues(lp.getPassword(),"password123");
	}
	@Test(dependsOnMethods="loginpage",invocationCount=4)
	public void getTitle() {
		gettingTitle();
	}
	
	@Ignore
	//@Test(dependsOnMethods="getTitle")
	public void ignoremethod() {
		System.out.println("ignore metghod");
	}
	
	
	@Test(dependsOnMethods="getTitle")
	public void terminatingbrowser() {
		System.out.println("browser terminating");
		terminating();
	}

}
