package Com.Paramaterization;

import org.openqa.selenium.By;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Com.Base.Base_Class;

public class DataProviders extends Base_Class {
	
	@BeforeClass
	public void launchbrowser() {
	browserLaunch("Chrome");
	impwaiting(10);
		
		
	}
	@Test(dataProvider="dp")
	   public void testfunctions(String email,String pwd) throws InterruptedException {
		get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.findElement(By.id("input-email")).sendKeys(email);
		driver.findElement(By.id("input-password")).sendKeys(pwd);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		
		//logout func
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@title='My Account']")).click();
		driver.findElement(By.xpath("//ul[@class='dropdown-menu dropdown-menu-right']//li[5]")).click();
		driver.findElement(By.xpath("(//a[text()='Login'])[2]")).click();
	}
	
	@DataProvider(name = "dp")
	public Object[][] datalist() {
		
		 Object data[][] =  {
				             {"sarathkumar123@gmail.com","sarath123"},
				             {"srinivasan123@gmail.com","srini123"},
				             {"kalavathi123@gmail.com","kala123"},
				             {"rajendranaidu123@gmail.com","Testingpass123"},
				             {"gurmurthy123@gmail.com","guru123"}
				
		                  };
		return data;
	}
	
	
	
	
	
	@AfterClass
	public void teardown() throws InterruptedException {
		Thread.sleep(2000);
		driver.close();
	}

}
