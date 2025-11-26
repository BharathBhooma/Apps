package jobsearch.apps;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.testng.Assert;

public class Edit {

	public static void main(String[] args) throws IOException
	{
		// TODO Auto-generated method stub

		FileInputStream fis = new FileInputStream("C:\\Users\\v-bbharath\\Downloads\\download.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet1 = workbook.getSheetAt(0);
		ArrayList<Integer> a = new ArrayList<Integer>(List.of(1,2,3,4,5,6));
		System.out.println(a);
		XSSFRow row = sheet1.getRow(8);
		XSSFCell c0 = row.getCell(0);
		c0.setCellValueImpl(6);
		XSSFCell cell = row.getCell(3);
	   cell.setCellValueImpl(500.5);
		
	}
}

