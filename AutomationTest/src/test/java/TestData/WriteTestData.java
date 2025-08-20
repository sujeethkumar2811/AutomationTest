package TestData;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteTestData 
{

	public static void main(String[] args) throws IOException 
	{
		
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\TestData\\myfile.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook();
		XSSFSheet sheet = wb.createSheet("data");
		
		XSSFRow row1 = sheet.createRow(0);
		row1.createCell(0).setCellValue("1");
		row1.createCell(1).setCellValue("29-05-2025");
		row1.createCell(2).setCellValue("Wednesday");
		
		XSSFRow row2 = sheet.createRow(1);
		row2.createCell(0).setCellValue("2");
		row2.createCell(1).setCellValue("30-05-2025");
		row2.createCell(2).setCellValue("Thursday");
		
		XSSFRow row3 = sheet.createRow(2);
		row3.createCell(0).setCellValue("3");
		row3.createCell(1).setCellValue("01-06-2025");
		row3.createCell(2).setCellValue("Friday");
		
		wb.write(file);
		wb.close();
		file.close();
		System.out.println("workbook created successfully");
				
		
	}

}
