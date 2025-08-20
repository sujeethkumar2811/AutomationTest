package WebTable;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class StaticWebTable {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		System.out.println("No of rows:"+rows);
		
		int columns = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		System.out.println("No of rows:"+columns);
		
		String value= driver.findElement(By.xpath("//table[@name='BookTable']//tr[6]//td[3]")).getText();
		System.out.println(value);
		
		//List<WebElement> allvalue= driver.findElements(By.xpath("//table[@name='BookTable']//tr//td"));
		
		for(int r=2;r<=rows;r++) 
		{
			
			for(int c=1;c<=columns;c++) 
			{
			String rc =driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
			//System.out.print(rc);
			System.out.print(rc+"\t");
			}
			System.out.println();
		}

	}

}
