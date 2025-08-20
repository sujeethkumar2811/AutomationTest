package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PageObjectModel 

{
    //without using page factory
	//Constructor
	WebDriver driver;
	
	PageObjectModel(WebDriver driver)
	{
		this.driver=driver;
	}	
	
	//Locators
	
    By var_txt_username = By.xpath("//input[@placeholder='Username']");
    By var_txt_password = By.xpath("//input[@placeholder='Password']");
    By var_bt_login = By.xpath("//button[normalize-space()='Login']");	
	
	//Action methods
	
    public void setUsername(String user)
    {
    	driver.findElement(var_txt_username).sendKeys(user);
    }
    
    public void setPassword(String pass)
    {
    	driver.findElement(var_txt_password).sendKeys(pass);
    }
    
    public void clickLogin(String login)
    {
    	driver.findElement(var_bt_login).click();
    }
	

}
