package TestData;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo2 {

	public static void main(String[] args) throws IOException 
	{
		
		
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\TestData\\data.xlsx");
		

		XSSFWorkbook wb = new XSSFWorkbook(file);
		XSSFSheet sheet= wb.getSheet("Sheet1");
		XSSFRow row =sheet.getRow(1);
		//XSSFCell cell = row.getCell(0);
		String username = row.getCell(0).getStringCellValue();
		
		String password = row.getCell(1).getStringCellValue();
		
		WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/pim/viewEmployeeList");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(username);  
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);  
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        System.out.println("Login attempted with: " + username + " / " + password);

        //driver.quit();
        wb.close();
        file.close();



	}

}
