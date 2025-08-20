package MouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/mobile-phones/b/?ie=UTF8&node=1389401031&ref_=nav_cs_mobiles");
		Thread.sleep(6000);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement MobAcc=driver.findElement(By.xpath("//span[@class='nav-a-content'][normalize-space()='Mobiles & Accessories']"));
		WebElement Apple=driver.findElement(By.xpath("//h3[text()='Mobile brands']/following-sibling::ul/li/a[text()='Mi']"));
		Actions act= new Actions(driver);
		
		act.moveToElement(MobAcc).moveToElement(Apple).click().build().perform();
		

	}

}
