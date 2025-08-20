package CheckBoxAndAlerts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckBox {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver = new ChromeDriver();
				
		driver.get("https://testautomationpractice.blogspot.com/");
		
		driver.manage().window().maximize();
		
		//Select single checkbox
		//driver.findElement(By.id("monday")).click();
		
		 //Select all the checkbox ----> take common attribute for all checkbox
		List<WebElement> chckBox = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		
		/* for(int i=0;i<chckBox.size();i++) {
			chckBox.get(i).click();			
		}
		
		for(WebElement checkBoxs:chckBox){		    
		    checkBoxs.click();		
		}
		*/
		
		
		//select last 3 checkbox
		//List<WebElement> chckBox = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		
		for(int i=4;i<7;i++) {
			chckBox.get(i).click();
		}
		
		Thread.sleep(3000);
		
		for(int i=4;i<7;i++) {
			if(chckBox.get(i).isSelected()) {
				chckBox.get(i).click();
			}
				
		}
		
		driver.quit();
	}

}
