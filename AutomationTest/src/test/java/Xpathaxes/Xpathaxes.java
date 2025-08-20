package Xpathaxes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathaxes {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();    
		driver.findElement(By.xpath("//div[@class='nav-div']//a[text()='Mobiles']")).click();
		driver.findElement(By.xpath("//div[@id='nav-subnav']/descendant::span[2]")).click();
		driver.findElement(By.xpath("//span[text()='Mobile Accessories']/parent::*")).click();
		driver.findElement(By.xpath("//span[text()='Adhesive Card Holders']/ancestor::span")).click();
		driver.findElement(By.xpath("(//i[@class='a-icon a-icon-checkbox'])[6]")).click();
		

	}

}


//div[@id='nav-progressive-subnav']/descendant::a[last()]