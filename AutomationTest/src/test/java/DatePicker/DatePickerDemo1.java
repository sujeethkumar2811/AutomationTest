package DatePicker;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerDemo1 
{
	
	static void selectfuturedate(WebDriver driver,String month,String year,String date) 
	{
	    while(true)
	    {
		     String mon = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		     String yr = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
		
		     if(mon.equals(month)&&yr.equals(year))
		     {
			     break;
		     }
		     driver.findElement(By.xpath("//span[text()='Next']")).click();
	    }
	    
	    List<WebElement> all=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tr//td/a"));
		for(WebElement alldate:all) 
		{
			if(alldate.getText().equals(date))
			alldate.click();
		}
	}
	
	/*static void selectpastdate(WebDriver driver,String month,String year,String date) 
	{
	    while(true)
	    {
		     String mon = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		     String yr = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
		
		     if(mon.equals(month)&&yr.equals(year))
		     {
			     break;
		     }
		     driver.findElement(By.xpath("//span[text()='Next']")).click();
	    }
	    
	    List<WebElement> all=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tr//td/a"));
		for(WebElement alldate:all) 
		{
			if(alldate.getText().equals(date))
			alldate.click();
		}
	}*/
	
	
	
	/*static void seldate(WebDriver driver,String date) 
	{
		List<WebElement> all=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tr//td/a"));
		for(WebElement alldate:all) 
		{
			if(alldate.getText().equals(date))
			alldate.click();
		}
		
	}*/

	public static void main(String[] args) 
	{
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		/*String date = "11";
		String month = "July";
		String year = "2027";
		*/
		
		//driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("05/15/2025");
		driver.findElement(By.xpath("//input[@id='datepicker']")).click();
		
		/*while(true)
		{
			String mon = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String yr = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			
			if(mon.equals(month)&&yr.equals(year))
			{
				break;
			}
			driver.findElement(By.xpath("//span[text()='Next']")).click();
		}
		
		List<WebElement> all=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tr//td/a"));
		for(WebElement alldate:all) 
		{
			if(alldate.getText().equals(date))
			alldate.click();
		}*/
		
		
		selectfuturedate(driver,"July","2027","11");
		//selectpastdate(driver,"April","2026","23");
		
	}
	

	
}
