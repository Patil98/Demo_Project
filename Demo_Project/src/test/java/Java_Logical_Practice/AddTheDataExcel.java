package Java_Logical_Practice;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class AddTheDataExcel {

	public static void main(String[] args) throws IOException {

		String data[][]= {
				{"username","password"},
				{"bhushan Patil","patil@123"},
				{"vinay","vinay@123"}		
		};

		FileOutputStream file = new FileOutputStream(new File("C:\\Users\\bvp13\\OneDrive\\Documents\\data.xlsx"));

		XSSFWorkbook xssf = new XSSFWorkbook();
		XSSFSheet sheet = xssf.createSheet("creds");


		for(int i=0; i<data.length; i++)
		{
			XSSFRow row = sheet.createRow(i);
			for(int j=0; j<data[i].length; j++)
			{
				row.createCell(j).setCellValue(data[i][j]);;
			}
		}

		xssf.write(file);
		xssf.close();
		file.close();


	}

}
