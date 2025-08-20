package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertions 
{
	WebDriver driver;
	@Test
	
	void testAssertions()
	{
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");	    
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        String exp_val ="OrangeHRM";
        String title = driver.getTitle();
       
        //Hard assertions
        Assert.assertEquals(exp_val, title);
        //Assert.assertNotEquals("ABC", 123);   //pass
        
        //Assert.assertTrue(true);    //pass
        //Assert.assertTrue(false);   //fail
        //Assert.assertFalse(false);  //pass
        //Assert.assertFalse(true);   //fail
		//Assert.fail();   // will fail the test
        driver.quit();
		
	}
	
	

}
