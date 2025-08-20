package MouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Tooltip {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://getbootstrap.com/docs/4.0/components/tooltips/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement tooltip = driver.findElement(By.xpath("//button[@type='button'][2]"));
		String tooltiptext=tooltip.getAttribute("title");
		System.out.println(tooltiptext);
		
		Actions action =new Actions(driver);
		WebElement tooltip2 = driver.findElement(By.xpath("//button[@type='button'][3]"));
		action.moveToElement(tooltip2).build().perform();
		String ps = driver.getPageSource();
		System.out.println(ps);
		Thread.sleep(3000);
		driver.quit();
		
		
		



	}

}
