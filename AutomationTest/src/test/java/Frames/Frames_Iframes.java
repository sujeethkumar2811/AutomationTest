package Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Frames_Iframes {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		Thread.sleep(5000);
		driver.manage().window().maximize();
		
		//frame1
		WebElement frame1=driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		driver.switchTo().frame(frame1);		
		driver.findElement(By.name("mytext1")).sendKeys("Welcome");
		
		// go back to page
		driver.switchTo().defaultContent();    //exit from frame
		
		//frame2
		WebElement frame2=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		driver.switchTo().frame(frame2);		
		driver.findElement(By.name("mytext2")).sendKeys("Test");
		
		// go back to page
		driver.switchTo().defaultContent();    //exit from frame
		
		//frame2
				WebElement frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
				driver.switchTo().frame(frame3);		
				driver.findElement(By.name("mytext3")).sendKeys("Java");
				
				driver.switchTo().frame(0);
				driver.findElement(By.xpath("//div[@id='i9']//div[@class='AB7Lab Id5V1']")).click();
				driver.switchTo().defaultContent();
				
				WebElement frame5=driver.findElement(By.xpath("//frame[@src='frame_5.html']"));
				driver.switchTo().frame(frame5);		
				driver.findElement(By.name("mytext5")).sendKeys("Testing");
				driver.findElement(By.linkText("https://a9t9.com")).click();
				//driver.switchTo().frame(1);
				//WebElement innerIframe = driver.findElement(By.tagName("iframe"));
				//driver.switchTo().frame(innerIframe);
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='Ui.Vision by a9t9 software - Image-Driven Automation']")));

				System.out.println("Logo is visible inside inner iframe: " + logo.isDisplayed());
	}

}
