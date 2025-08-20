package DropDown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenDropDown {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/pim/viewEmployeeList");
		driver.manage().window().maximize();
		WebElement txtusername= driver.findElement(By.xpath("//input[@placeholder='Username']"));
	    txtusername.sendKeys("Admin");
	    WebElement password= driver.findElement(By.xpath("//input[@placeholder='Password']"));		
		password.sendKeys("admin123");
		driver.findElement(By.className("oxd-select-text-input")).click();
		//driver.findElement(By.xpath("//div[contains(text(),'Freelance')]")).click();
		
		//code not completed
	}
	

}
