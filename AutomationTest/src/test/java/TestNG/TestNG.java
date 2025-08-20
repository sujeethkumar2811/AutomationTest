package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestNG 
{
	WebDriver driver;
	@BeforeClass
	void setup()
	{
		driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@Test(priority=1)
	void openapp()
	{
		
	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	        driver.manage().window().maximize();
	        System.out.println("Application is launched...");
	}
	@Test(priority=2)
	void login()
	{ 
		    driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");	    
	        driver.findElement(By.name("password")).sendKeys("admin123");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();

	        //System.out.println("Attempted login with: " + username + " / " + password);
		    System.out.println("Login creds are entered...");
		    //driver.quit();
	}
	
	@Test(priority=3)
	void logout()
	{
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		System.out.println("Successfully logged out...");
		
	}
	
	@AfterClass
	void closebroswer() 
	{
		driver.quit();
	}
	

}
