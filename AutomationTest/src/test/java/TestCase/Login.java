package TestCase;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login 
{

	public static void main(String[] args) 
	{
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement txtusername= driver.findElement(By.xpath("//input[@placeholder='Username']"));
	    txtusername.sendKeys("Admin");
	    WebElement password= driver.findElement(By.xpath("//input[@placeholder='Password']"));		
		password.sendKeys("admin123");
		driver.findElement(By.className("oxd-select-text-input")).click();


	}

}
