package Com.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import Com.Base.Base_Class;
import Com.Pom.LoginPage;

public class Paramaetarization extends Base_Class {
	LoginPage lp;
	//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

  @BeforeSuite
  public void suit() {
	  System.out.println("verified once testcases");
 }
  @BeforeTest	
  public void browserlaunch() {
	 browserLaunch("Chrome");
 }

  @BeforeClass
  public void launchURL() {
	 get("https://adactinhotelapp.com/");
 }
 
  
  @Test(priority=0)
  @Parameters({"Username"})
  public void username(String user) {
	  LoginPage lp=new LoginPage();
	 passvalues(lp.getusername(),user);
 }

  
  
  @Test(priority=1)
  @Parameters({"Password"})
  public void password(String passw) throws InterruptedException {
	  LoginPage lp=new LoginPage();
	 sleeping(2000);
	 passvalues(lp.getPassword(),passw);
	
 }
  @Test(priority=2)
  public void loginbutton()  {
	  driver.findElement(By.xpath("//input[@id='login']")).click();
		
	
 }
  @AfterClass
  public void gettitle() {
	 gettingTitle();
 }
  @AfterTest
  public void terminate() {
	 terminating();
 }
  @AfterSuite
  public void Asuit() {
	System.out.println("successfully verified TestCases");
 }









}
