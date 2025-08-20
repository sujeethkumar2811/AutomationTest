package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class GroupingTest2 extends BaseTest
{
    //WebDriver driver;
	@Test(priority=1,groups= {"Test2"})
	void SearchAdmin()
	{
		    driver.findElement(By.xpath("//span[text()='Admin']")).click();
		    driver.findElement(By.xpath("//div[@class='oxd-input-group oxd-input-field-bottom-space']//input[@class='oxd-input oxd-input--active']")).sendKeys("Admin");
		    driver.findElement(By.xpath("//button[@type='submit']")).click();
		    Boolean verify = driver.findElement(By.xpath("//div[text()='Admin'][1]")).isDisplayed();
		    
	}    
	
	@Test(priority=2,groups= {"Test2"})
	void logout()
	{
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		System.out.println("Successfully logged out...");
	}	
}
