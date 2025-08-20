package PageObjectModel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginOrangeHRM extends UsingPageFactory
{

	loginOrangeHRM(WebDriver driver) 
	{
		super(driver);
		
	}

	public static void main(String[] args) 
	{
		WebDriver driver;
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		UsingPageFactory a = new UsingPageFactory(driver);
		a.setUsername("Admin");
		a.setPassword("admin123");
		a.clickLogin(null);
		

	}

}
