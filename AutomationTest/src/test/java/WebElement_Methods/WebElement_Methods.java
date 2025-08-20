package WebElement_Methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElement_Methods {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();
		
		//get methods
		//get(Url)
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		//get title()
		System.out.println(driver.getTitle());
		//driver.getTitle();
		
		//getcurrenturl
		System.out.println(driver.getCurrentUrl());
		
		//getpagesource
		//System.out.println(driver.getPageSource());
		
		//getwindowhandle
		System.out.println(driver.getWindowHandle());
		
		driver.get("https://testautomationpractice.blogspot.com/");
		//getwindowhandles
		System.out.println(driver.getWindowHandles());
		
		driver.quit();

	}

}
