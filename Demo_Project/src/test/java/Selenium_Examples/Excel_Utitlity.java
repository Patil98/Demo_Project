package Selenium_Examples;

import java.io.File;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excel_Utitlity {
	
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		Workbook wkb = WorkbookFactory.create(new File("C:\\Users\\bvp13\\OneDrive\\Documents\\data.xlsx"));
		Sheet sheet = wkb.getSheet("Sheet5");
		int rowCount = sheet.getLastRowNum();
		short cellCount = sheet.getRow(0).getLastCellNum();
		
		DataFormatter df = new DataFormatter();
		
		for(int r=0; r<=rowCount; r++)
		{
			for(int c=0; c<cellCount; c++)
			{
				Cell cellvalue = sheet.getRow(r).getCell(c);
				String formatCellValue = df.formatCellValue(cellvalue);
				System.out.print(formatCellValue+" | ");
			}
			System.out.println();
		}
		
		
		
	}

}
