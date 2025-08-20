package DropDown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BootstapDropDown {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.jquery-az.com/boots/demo.php?ex=63.0_2");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//button[contains(@class,'multiselect')]")).click();
		List<WebElement> value = driver.findElements(By.xpath("//label[contains(@class,'checkbox')]"));
		System.out.println("Options present under dropdown:"+value.size());
		
		for(WebElement val:value) {
			//val.click();
			if(val.getText().equals("C#") || val.getText().equals("Oracle")) {
				val.click();
			}
			System.out.println(val.getText());
		
		}
		for(WebElement val:value) {
			val.click();
			System.out.println(val.getText());
		
		}
				

	}

}
