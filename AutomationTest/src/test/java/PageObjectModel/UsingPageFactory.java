package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UsingPageFactory 
{
	    //using page factory
		//Constructor
		WebDriver driver;
		
		UsingPageFactory(WebDriver driver)
		{
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}	
		
		//Locators
		/*
	    By var_txt_username = By.xpath("//input[@placeholder='Username']");
	    By var_txt_password = By.xpath("//input[@placeholder='Password']");
	    By var_bt_login = By.xpath("//button[normalize-space()='Login']");	
		*/
		
		@FindBy(xpath="//input[@placeholder='Username']") WebElement var_txt_username;
		@FindBy(xpath="//input[@placeholder='Password']") WebElement var_txt_password;
		@FindBy(xpath="//button[normalize-space()='Login']") WebElement var_bt_login;
		
		//Action methods
		
	    public void setUsername(String user)
	    {
	    	var_txt_username.sendKeys(user);
	    }
	    
	   
		public void setPassword(String pass)
	    {
	    	var_txt_password.sendKeys(pass);
	    }
	    
	    public void clickLogin(String login)
	    {
	    	var_bt_login.click();
	    }
		


}
