package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;



public class TC3 
{
	WebDriver driver;
	@Test
	void logout()
	{ 
			driver = new ChromeDriver();
			driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		    driver.findElement(By.xpath("//a[text()='Logout']")).click();
		    System.out.println("Successfully logged out...");
	}
	
	
	@AfterTest
	void CloseBrowser()
	{
		driver.quit();
	}
  
}


