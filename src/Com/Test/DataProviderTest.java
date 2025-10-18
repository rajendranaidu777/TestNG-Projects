package Com.Test;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.*;
import Com.Base.Base_Class;
import Com.Pom.RedBus_POM;

public class DataProviderTest extends Base_Class {
	@BeforeClass
	public static void launchbrowser() {
		browserLaunch("Chrome");
		get("https://www.redbus.in/");
		System.out.println("Launching browser successfully");
	}
	@DataProvider(name = "addressData")
	public String[][] getRoutes(){
		               return new String[][]{{"Hyderabad","Bangalore"},
	                                {"Chennai","Hyderabad"},
	                                {"Mumbai","Chennai"}
		                            };
    
	}        
	@Test(priority=1,dataProvider = "addressData")
	public static void busaddresses(String fromcity,String tocity) throws InterruptedException {
		RedBus_POM rp=new RedBus_POM();
		Thread.sleep(2000);
		rp.getFrom().click();
		Thread.sleep(2000);
		WebElement activeElement = driver.switchTo().activeElement();
		activeElement.sendKeys(fromcity);
		List<WebElement> suggestions = driver.findElements(By.xpath("//div[contains(@class,'searchCategory___993266')]//div[@role='heading']"));
		try {
		for(WebElement suggestcity:suggestions ) {
			String city=suggestcity.getText();
			
			if(city.equals(fromcity)) {
				Thread.sleep(2000);
				suggestcity.click();
			}
		}
		}
		catch(Exception e) {}
		Thread.sleep(2000);
		System.out.println("passing address");
	
	
	//@Test(priority=2)
	//public void to(String tocity) throws InterruptedException {
		//RedBus_POM rp=new RedBus_POM();
		Thread.sleep(2000);
		rp.getTo().click();
		WebElement activeElement2 = driver.switchTo().activeElement();
		Thread.sleep(2000);
		activeElement2.sendKeys(tocity);
		List<WebElement> sugestions = driver.findElements(By.xpath("//div[contains(@class,'searchCategory___993266')]//div[@role='option']"));
		try {
		for(WebElement suggest:sugestions) {
			String city2=suggest.getText();
			
			if(city2.contains(tocity)) {
				suggest.click();
			}
		
		}
		}
		catch (Exception e){
			
		}
	}
	
	@Test(priority=3,dependsOnMethods={"busaddresses"})
	public void datepick() throws InterruptedException {
		RedBus_POM rp=new RedBus_POM();
		Thread.sleep(3000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		rp.datepicker();
		System.out.println("click the date");
		
		Thread.sleep(4000);
		  List<WebElement> dates= driver.findElements(By.xpath("//ul[contains(@class,'datesWrap___add8bb')]//li"));
			 for(WebElement date:dates) {
		    	  
				 if(date.getText().equals("10")) {
		    		  date.click();
		    	      break;
		    	  }
			 }

	
	}
	@Test(priority=4,dependsOnMethods= {"datepick"})
	public void search() throws InterruptedException {
		Thread.sleep(2000);
		RedBus_POM rp=new RedBus_POM();
	    try {
		clicking(rp.getSearch());
	    }
	    catch(Exception e) {
	    	
	    }

	}



	@AfterClass
	public void close() throws InterruptedException {
		Thread.sleep(2000);
		closeing();
	}

}
