package Com.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

import Com.Base.Base_Class;
import Com.Pom.LoginPage;

public class PriorityTesting extends Base_Class {
	

	
	@Test(priority=0)
	public void browserlaunch() {
		
		//ChromeOptions options=new ChromeOptions();
		//options.addArguments("--headless");
		System.out.println("Launching browser");
		browserLaunch("Chrome");
	}
	@Test(priority=1)
	public void openapp() {
		System.out.println("open app");
		LoginPage lp=new LoginPage();
		get("https://adactinhotelapp.com/");
	}
	@Test(priority=2)
	public void loginpage() {
		System.out.println("login the page");
		LoginPage lp=new LoginPage();
		passvalues(lp.getusername(),"engineeringcollege");
		passvalues(lp.getPassword(),"password123");
	}
	@Test(priority=3,invocationCount=3)
	public void getTitle() {
		gettingTitle();
	}
	@Ignore
	@Test(priority=4)
	public void ignoremethod() {
		System.out.println("ignore metghod");
	}
	
	@Test(priority=5)
	public void terminatingbrowser() {
		System.out.println("browser terminating");
		terminating();
	}

}
