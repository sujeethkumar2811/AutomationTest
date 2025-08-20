package FileUpload;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload 
{

	public static void main(String[] args) 
	{
		
		WebDriver driver = new ChromeDriver();		
		driver.get("https://testautomationpractice.blogspot.com/");		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@id='singleFileInput']")).sendKeys("C:\\Users\\Sujee\\OneDrive\\Pictures\\Screenshots\\Screenshot 2025-05-20 150037.png");
		//driver.findElement(By.xpath("//input[@id='multipleFilesInput']")).sendKeys("C:\\Users\\Sujee\\OneDrive\\Pictures\\Screenshots\\Screenshot 2025-05-20 150037.png");
		String file1= "C:\\Users\\Sujee\\OneDrive\\Pictures\\Screenshots\\Screenshot 2025-05-20 150037.png";
		String file2= "C:\\Users\\Sujee\\OneDrive\\Pictures\\Screenshots\\Screenshot 2025-05-17 134422.png";
		driver.findElement(By.xpath("//input[@id='multipleFilesInput']")).sendKeys(file1+"\n"+file2);

	}

}
