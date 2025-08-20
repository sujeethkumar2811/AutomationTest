package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParallelTesting 
{
WebDriver driver;
	
	@BeforeClass()
	@Parameters({"browser"})
	void setup(String br)
	{
		switch(br)
		{
		case "chrome" : driver = new ChromeDriver();
		break;
		case "edge" : System.setProperty("webdriver.edge.driver", "C:\\Eclipse\\msedgedriver.exe");
			driver = new EdgeDriver();
		break;
		default : System.out.println("Invalid browser");
		return;
		}
		//driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();		
	}
	
	@Test(priority=1)
	void login()
	{ 
		    driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");	    
	        driver.findElement(By.name("password")).sendKeys("admin123");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	}       
	
	@Test(priority=3)
	void SearchAdmin()
	{
		
		    driver.findElement(By.xpath("//span[text()='Admin']")).click();
		    driver.findElement(By.xpath("//div[@class='oxd-input-group oxd-input-field-bottom-space']//input[@class='oxd-input oxd-input--active']")).sendKeys("Admin");
		    driver.findElement(By.xpath("//button[@type='submit']")).click();
		    Boolean verify = driver.findElement(By.xpath("//div[text()='Admin'][1]")).isDisplayed();
		    Assert.assertEquals(true, verify);
		    
	}    
	
	@Test(priority=4)
	void logout()
	{
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		System.out.println("Successfully logged out...");
		
	}	
	
	@AfterClass()
	void Teardown()
	{
		driver.quit();
	}


}
