package CaptureScreenshot;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshots {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();		
		driver.get("https://testautomationpractice.blogspot.com/");		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		TakesScreenshot ts =(TakesScreenshot)driver;
		
		//method 1- take SS of full page
		File sourceFile = ts.getScreenshotAs(OutputType.FILE);
		File targetFile = new File("C:\\Users\\Sujee\\OneDrive\\Pictures\\Screenshots\\fullscreen.png");
		//File targetFile = new File(System.getProperty("user.dir")+"\\Screenshot\\fullscreen2.png");
		sourceFile.renameTo(targetFile);
		
		//method 2- take SS of specific section
		WebElement SS = driver.findElement(By.xpath("//div[@id='HTML15']"));
		File sourceFile1=SS.getScreenshotAs(OutputType.FILE);
		File targetFile1 = new File("C:\\Users\\Sujee\\OneDrive\\Pictures\\Screenshots\\SpecificSS.png");
		sourceFile1.renameTo(targetFile1);
		
		//method 3- take SS of specific element
		WebElement ele = driver.findElement(By.xpath("//h1[normalize-space()='Automation Testing Practice']"));
		File sourceFile2 = ele.getScreenshotAs(OutputType.FILE);
		File targetFile2 = new File(System.getProperty("user.dir")+"\\Screenshot\\ele.png");
		sourceFile2.renameTo(targetFile2);
		
		driver.quit();
	
		

	}

}
