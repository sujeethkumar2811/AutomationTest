package TestData;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadTestData 
{

	public static void main(String[] args) throws IOException 
	{
		
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\TestData\\data.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(file);
		XSSFSheet sheet = wb.getSheet("Sheet1");
		int totalrow = sheet.getLastRowNum();
		int cell = sheet.getRow(1).getLastCellNum();
		System.out.println("Total no of rows: "+totalrow);
		System.out.println("Total no of cell: "+cell);
		
		for(int r=0;r<=totalrow;r++) 
		{
			XSSFRow crrt = sheet.getRow(r);
			
			for(int c=0;c<cell;c++) 
			{
				System.out.print(crrt.getCell(c).toString()+"\t");
			}
			System.out.println();
		}
		
		wb.close();
		file.close();

	}

}
