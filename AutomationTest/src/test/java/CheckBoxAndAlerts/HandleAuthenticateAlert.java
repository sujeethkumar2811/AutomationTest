package CheckBoxAndAlerts;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.security.UserAndPassword;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandleAuthenticateAlert {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		//method 1 - directly passing creds (admin:admin)
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		
		/*//method 2
		driver.get("https://the-internet.herokuapp.com/basic_auth");
		WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));
		Alert alert =wait.until(ExpectedConditions.alertIsPresent());
		alert.authenticateUsing(new UsernameAndPassword("admin","admin"));  */
		
		

	}

}
