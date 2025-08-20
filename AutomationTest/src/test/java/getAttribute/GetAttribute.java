package getAttribute;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttribute 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println(driver.getCurrentUrl());
		WebElement element = driver.findElement(By.xpath("//input[@placeholder='Username']"));
		String Name = element.getAttribute("name");
		String Class = element.getAttribute("class");
		
		System.out.println("attribute value of name is: "+Name);
		System.out.println("attribute value of class is: "+Class);


	}

}
