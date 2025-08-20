package TestNG;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class GroupingTest1 extends BaseTest 
{

//WebDriver driver;
	
	/*@Test(priority=1,groups= {"Test1"})
	void launchapp()
	{
		//driver = new ChromeDriver();
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();		
	}*/
	
	@Test(priority=1,groups= {"Test1"})
	void login()
	{ 
		    driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");	    
	        driver.findElement(By.name("password")).sendKeys("admin123");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	}       
	
	@Test(priority=3,dependsOnMethods= {"login"})
	void SearchAdmin()
	{
		
		    driver.findElement(By.xpath("//span[text()='Admin']")).click();
		    driver.findElement(By.xpath("//div[@class='oxd-input-group oxd-input-field-bottom-space']//input[@class='oxd-input oxd-input--active']")).sendKeys("Admin");
		    driver.findElement(By.xpath("//button[@type='submit']")).click();
		    Boolean verify = driver.findElement(By.xpath("//div[text()='Admin'][1]")).isDisplayed();
		    
	}    
	
	@Test(priority=4,dependsOnMethods= {"SearchAdmin"})
	void logout()
	{
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		System.out.println("Successfully logged out...");
		driver.quit();
	}	

	
	
	
}
