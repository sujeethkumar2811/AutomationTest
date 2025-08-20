package TestData;

import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo1 
{

		    public static void main(String[] args) throws Exception 
		    {

		        // Load Excel
		        FileInputStream fis = new FileInputStream(new File(System.getProperty("user.dir")+"\\TestData\\data.xlsx"));
		        Workbook workbook = WorkbookFactory.create(fis);
		        Sheet sheet = workbook.getSheet("Sheet1");

		        // Step 1: Read headers (first row)
		        Row headerRow = sheet.getRow(0);
		        Map<String, Integer> headerMap = new HashMap<>();

		        for (Cell cell : headerRow) 
		        {
		            headerMap.put(cell.getStringCellValue(), cell.getColumnIndex());
		        }

		        // Step 2: Read first data row (row 1 = second row in Excel)
		        Row dataRow = sheet.getRow(1);
		        String username = dataRow.getCell(headerMap.get("Username")).getStringCellValue();
		        String password = dataRow.getCell(headerMap.get("Password")).getStringCellValue();

		        // Step 3: Selenium login using that data
		        WebDriver driver = new ChromeDriver();
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/pim/viewEmployeeList");
		        driver.manage().window().maximize();

		        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(username);  
		        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);  
		        driver.findElement(By.xpath("//button[@type='submit']")).click();

		        System.out.println("Login attempted with: " + username + " / " + password);

		        //driver.quit();
		        workbook.close();
		        fis.close();
		    }
		

	

}
