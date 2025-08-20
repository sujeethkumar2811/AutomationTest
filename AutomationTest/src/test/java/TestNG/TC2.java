package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TC2 
{
WebDriver driver;
	
	@BeforeTest
	void setup()
	{
		driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
	}
	
	@Test
	void login()
	{ 
		
		    driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");	    
	        driver.findElement(By.name("password")).sendKeys("admin123");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();

	        //System.out.println("Attempted login with: " + username + " / " + password);
		    System.out.println("Login creds are entered...");
	}
	
	
	/*@Test
	void login()
	{ 
		    driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");	    
	        driver.findElement(By.name("password")).sendKeys("admin123");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();

	        //System.out.println("Attempted login with: " + username + " / " + password);
		    System.out.println("Login creds are entered...");
		    
		    
	}
	
	@AfterMethod
	void logout()
	{
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		System.out.println("Successfully logged out...");
	}	
	
	@Test(priority=1)
	void SearchAdmin()
	{
		
		    driver.findElement(By.xpath("//span[text()='Admin']")).click();
		    driver.findElement(By.xpath("//div[@class='oxd-input-group oxd-input-field-bottom-space']//input[@class='oxd-input oxd-input--active']")).sendKeys("Admin");
		    driver.findElement(By.xpath("//button[@type='submit']")).click();
		    Boolean verify = driver.findElement(By.xpath("//div[text()='Admin'][1]")).isDisplayed();
		    
	}    
	
	@Test(priority=2)
	void Dashboard()
	{
		Boolean ds = driver.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed();
		System.out.println("Dashboard header is visible...");
	}*/
}
