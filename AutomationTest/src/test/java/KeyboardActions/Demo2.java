package KeyboardActions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Demo2 
{

	public static void main(String[] args) 
	{
		
		WebDriver driver = new ChromeDriver();		
		driver.get("https://www.opencart.com/index.php?route=cms/demo");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement reglk= driver.findElement(By.xpath("//a[text()='Blog']"));
		Actions act = new Actions(driver);
		act.keyDown(Keys.CONTROL).click(reglk).keyUp(Keys.CONTROL).perform();
		List<String> win = new ArrayList(driver.getWindowHandles());
		driver.switchTo().window(win.get(1));
		driver.findElement(By.xpath("//input[@name='filter_search']")).sendKeys("Sujeeth");
		driver.switchTo().window(win.get(0));
		driver.findElement(By.xpath("//input[@name='newsletter']")).sendKeys("Test@gmail.com");
		
		//driver.findElement(By.xpath("//input[@name='newsletter']")).sendKeys("Test@gmail.com");
		
	}

}
