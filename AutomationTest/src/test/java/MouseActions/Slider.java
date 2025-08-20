package MouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slider 
{

	public static void main(String[] args) 
	{
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//div[@id='slider-range']//div
		WebElement left=driver.findElement(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default'][1]"));
		System.out.println(left.getLocation());             //(846, 2021)
		Actions act = new Actions(driver);
		//act.moveToLocation(796, 2021).build().perform();
		//act.dragAndDropBy(left, -1.5, 0).perform();
		act.clickAndHold(left).moveByOffset(-1, 0).release().perform();
		System.out.println(left.getLocation());
		
		



	}

}
