package SeleniumDay1;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Locators {

	public static void main(String[] args) {

	WebDriver driver = new ChromeDriver();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().window().maximize();
	//driver.findElement(By.name("username")).sendKeys("Admin");
	//driver.findElement(By.name("password")).sendKeys("admin123");
	//driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
	//driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Admin");
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
	username.sendKeys("Admin");
	WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
	password.sendKeys("admin123");
	
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	
	//using index
	//WebElement test1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[contains(@class,'oxd-main-menu-item--name')])[1]")));
	WebElement test1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(@class,'oxd-main-menu-item--name')and text()='Time']")));
	test1.click();
		

	}

}

//*[@id="nav-xshop"]/ul/li[6]/div/a
//html/body/div[1]/header/div/div[6]/div[2]/div/div/ul/li[6]/div/a