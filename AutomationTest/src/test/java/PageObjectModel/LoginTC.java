package PageObjectModel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTC 
{

	WebDriver driver;
	
	@BeforeClass
	void setup()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	}
	
	@Test
	void testlogin() throws InterruptedException
	{
		UsingPageFactory a = new UsingPageFactory(driver);
		
		a.setUsername("Admin");
		a.setPassword("admin123");
		a.clickLogin(null);	
		
		Boolean txt_verify = driver.findElement(By.xpath("//h6[normalize-space()='Dashboard']")).isDisplayed();
		System.out.println("dashboard is visible.."+ txt_verify);
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
	}
	
	@AfterClass
	void Teardown()
	{
		driver.quit();
	}


	
}
