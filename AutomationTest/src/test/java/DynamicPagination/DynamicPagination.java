package DynamicPagination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicPagination {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://demo3x.opencartreports.com/admin/index.php?route=customer/customer&user_token=Ta6TCKOTLduLxOBH2GalnbF4DQPNcLIw");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("demo");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("demo");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//li[@id='menu-customer']")).click();
		driver.findElement(By.linkText("Customers")).click();
		
		//Showing 1 to 7 of 7 (1 Pages)
		String text =driver.findElement(By.xpath("//div[contains(text(),'Showing')]")).getText();
		int page=Integer.parseInt(text.substring(text.indexOf("(")+1,text.indexOf("Pages")-1));
		System.out.println(page);
		
		/*for(int p=1;p<=page;p++) 
		{
			if()
		}*/
		
		
		
		
		
	}

}
