package DatePicker;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerDemo2 
{

	public static void main(String[] args) 
	{

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		String date = "1";
		driver.findElement(By.id("txtDate")).click();
		driver.findElement(By.xpath("//select[@class='ui-datepicker-month']")).click();
		driver.findElement(By.xpath("//option[text()='Mar']")).click();
		driver.findElement(By.xpath("//select[@class='ui-datepicker-year']")).click();
		driver.findElement(By.xpath("//option[text()='2021']")).click();
		
		driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//a[text()='1']")).click();
		driver.findElement(By.id("start-date")).sendKeys("11112025");
		driver.findElement(By.id("end-date")).sendKeys("04012026");
		

	}

}
