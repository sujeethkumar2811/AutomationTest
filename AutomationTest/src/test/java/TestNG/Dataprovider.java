package TestNG;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataprovider 
{
	WebDriver driver;
	
	@BeforeClass
	void setup()
	{
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));			
	}
	
	@Test(dataProvider="dp")
	void Login(String username, String pwd)
	{
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(username);	    
        driver.findElement(By.name("password")).sendKeys(pwd);
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Boolean text =driver.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed();
        if (text) {
            Assert.assertTrue(true);
        } else {
            Assert.fail("Login failed - Dashboard not displayed");
        }
	}
	
	@AfterClass
	void Teardown()
	{
		driver.quit();
	}
	
	@DataProvider(name="dp")
	
		public Object[][] logindata() throws IOException {
	        String path = System.getProperty("user.dir") + "\\TestData\\data.xlsx";
	        FileInputStream file = new FileInputStream(path);
	        XSSFWorkbook wb = new XSSFWorkbook(file);
	        XSSFSheet sheet = wb.getSheet("Sheet1");

	        int rowCount = sheet.getPhysicalNumberOfRows();
	        int colCount = sheet.getRow(0).getLastCellNum();
	        Object[][] data = new Object[rowCount - 1][colCount];

	        for (int i = 1; i < rowCount; i++) {
	            XSSFRow row = sheet.getRow(i);
	            for (int j = 0; j < colCount; j++) {
	                XSSFCell cell = row.getCell(j);
	                data[i - 1][j] = cell.toString();
	            }
	        }

	        wb.close();
	        file.close();
	        return data;
	}
	

}

/*public Object[][] logindata() throws IOException
	{
		//String path= System.getProperty("user.dir"+"//TestData//testdata.xlsx");
		//FileInputStream file = new FileInputStream(path);
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\TestData\\testdata.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(file);
		XSSFSheet sheet = wb.getSheet("Sheet1");
		
		int rowCount = sheet.getPhysicalNumberOfRows();
        int colCount = sheet.getRow(0).getLastCellNum();
        Object[][] data = new Object[rowCount - 1][colCount];

        for (int i = 1; i < rowCount; i++) {
            XSSFRow row = sheet.getRow(i);
            for (int j = 0; j < colCount; j++) {
                XSSFCell cell = row.getCell(j);
                data[i - 1][j] = cell.toString();
            }
        }
        
        wb.close();
        file.close();
		return data;
 */
