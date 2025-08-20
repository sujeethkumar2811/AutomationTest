package NavigationMethod;

import java.net.MalformedURLException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationMethod {

	public static void main(String[] args) throws MalformedURLException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				
		/* URL myurl = new URL("https://www.opencart.com/index.php?route=cms/demo");
		driver.navigate().to(myurl);
		
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().refresh(); */
		
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		
		Set<String> windowsId= driver.getWindowHandles();
		
		/* 
		  // Approach1 convert set into List
		
		List<String> windowlist = new ArrayList(windowsId);
	
		String parentId=windowlist.get(0);
		String childId=windowlist.get(1);
		
		//Switch to child window
		driver.switchTo().window(childId);
		System.out.println(driver.getTitle());
		
		// Switch to parent window
		driver.switchTo().window(parentId);
		System.out.println(driver.getTitle());	
		*/
		
		//Approach2 using for loop
		
		for(String win:windowsId) {
			String title=driver.switchTo().window(win).getTitle();
			if(title.equals("OrangeHRM"))
			{
				System.out.println(driver.getCurrentUrl());
			}
			
		}
		
		

		
	}

}
