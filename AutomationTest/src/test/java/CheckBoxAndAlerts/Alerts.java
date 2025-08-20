package CheckBoxAndAlerts;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Alerts {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("alertBtn")).click();
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		driver.findElement(By.id("confirmBtn")).click();
		Thread.sleep(3000);
		Alert confirmationAlert = driver.switchTo().alert();
		confirmationAlert.dismiss();
		
		driver.findElement(By.id("promptBtn")).click();
		Thread.sleep(3000);
		Alert promptAlert = driver.switchTo().alert();
		promptAlert.sendKeys("Selenium");
		promptAlert.accept();
		
		driver.findElement(By.id("promptBtn")).click();
		Thread.sleep(3000);
		Alert promptAlert1 = mywait.until(ExpectedConditions.alertIsPresent());
		promptAlert1.sendKeys("Practice");
		promptAlert1.accept();
		
		//driver.quit();
		
		//driver.switchTo().alert().
		
		
	}

}
