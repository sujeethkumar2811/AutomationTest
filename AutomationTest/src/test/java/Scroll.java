import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Scroll 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Dimension d = new Dimension(1920, 1080);
		
        driver.manage().window().setSize(d);
        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");	    
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        String exp_val ="OrangeHRM";
        String title = driver.getTitle();
        Actions action = new Actions(driver);
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement srl = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Employee Distribution by Location']")));
        action.scrollToElement(srl).perform();        

	}

}
