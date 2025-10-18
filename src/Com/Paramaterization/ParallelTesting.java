package Com.Paramaterization;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.*;

import Com.Base.Base_Class;

public class ParallelTesting extends Base_Class {
	@BeforeClass
	@Parameters({"browser","url"})
	public void launchbrowser(String browlaunch,String urllaunch) {
		browserLaunch(browlaunch);
		get(urllaunch);
	}
	@Test(priority=0)
	public void testlogo() throws InterruptedException {
		Thread.sleep(2000);
		boolean status = driver.findElement(By.xpath("//div[@class='orangehrm-login-branding']//img")).isDisplayed();
		Assert.assertEquals(status,true);
	}
	@Test(priority=1,dependsOnMethods="testlogo")
	public void title() throws InterruptedException {
	sleeping(2000);
	Assert.assertEquals(driver.getTitle(),"OrangeHRM");	
	}
	
	@Test(priority=2,dependsOnMethods="title")
	public void testURL() throws InterruptedException {
		sleeping(2000);
		Assert.assertEquals(driver.getCurrentUrl(),"https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	@AfterClass
	public void terminatebrow() {
		driver.close();
	}
	
	
	

}
