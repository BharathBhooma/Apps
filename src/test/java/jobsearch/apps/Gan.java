package jobsearch.apps;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;
public class Gan{
@Test
public void Ga() throws IOException{
		

		// TODO Auto-generated method stub

		FileInputStream fis = new FileInputStream("C:\\Users\\v-bbharath\\OneDrive - Microsoft\\Desktop\\GG.xlsx");
		//FileInputStream fis = new FileInputStream("C:\\Users\\v-bbharath\\Downloads\\download.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheetAt(0);
		XSSFRow row = sheet.getRow(3);
		XSSFCell cell = row.getCell(3);
		
	//	cell.setCellValue(32);
				
		System.out.println(cell.getStringCellValue());
	//	System.out.println(row);
		//System.out.println(sheet);
			
	}

}
