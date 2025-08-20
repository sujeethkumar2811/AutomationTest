package DropDown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDown {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement drpdwn = driver.findElement(By.id("country"));
		Select cntrydrpdwn = new Select(drpdwn);
		//cntrydrpdwn.selectByVisibleText("Germany");
		//cntrydrpdwn.selectByValue("uk");
		//cntrydrpdwn.selectByIndex(5);
		
		//Capture no.of options in dropdown
		List<WebElement> options= cntrydrpdwn.getOptions();
		System.out.println("List of options in dropdown:"+options.size());
		
		/*for(int i=0;i<options.size();i++) {
			System.out.println(options.get(i).getText());
		}*/
		
		for(WebElement drpdnValue:options) {
			System.out.println(drpdnValue.getText());
		}

	}

}
