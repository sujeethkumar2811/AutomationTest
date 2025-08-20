package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutor 
{

	public static void main(String[] args) throws InterruptedException 
	{
		

		WebDriver driver = new ChromeDriver();		
		driver.get("https://testautomationpractice.blogspot.com/");		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement name = driver.findElement(By.xpath("//input[@id='name']")); // sendkeys() - passing parameter
		JavascriptExecutor js = (JavascriptExecutor)driver;		
		js.executeScript("arguments[0].setAttribute('value','Sujeeth')",name);
		
		
		WebElement btn = driver.findElement(By.xpath("//input[@id='male']")); // Click()
		js.executeScript("arguments[0].click()",btn);  
		
		// js dropdown
		// method 1 - using pixel
		js.executeScript("window.scrollBy(0,1200)", " ");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//method 2 - scroll using visible text
		WebElement text=driver.findElement(By.xpath("//h2[text()='Dynamic Web Table']"));
		js.executeScript("arguments[0].scrollIntoView();",text);
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		// method 3 - scroll till end of the page
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//Upload Files
		WebElement text2=driver.findElement(By.xpath("//h2[text()='Upload Files']"));
		js.executeScript("arguments[0].scrollIntoView();",text2);
		System.out.println(js.executeScript("return window.pageYOffset;"));
		Thread.sleep(5000);
		
		//C:\Users\Sujee\OneDrive\Pictures\Screenshots\Screenshot 2025-05-20 150037
		WebElement upload = driver.findElement(By.xpath("//input[@id='singleFileInput']"));
		//upload.click();
		upload.sendKeys("C:\\Users\\Sujee\\OneDrive\\Pictures\\Screenshots\\Screenshot 2025-05-20 150037.png");
		
		
		
		
		
		
		
		
		

	}

}
