package jobsearch.apps;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class String {

	public static void main(java.lang.String[] args) throws IOException {
		// TODO Auto-generated method stub

		FileInputStream fis = new FileInputStream("C:\\Users\\v-bbharath\\Downloads\\download.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		ArrayList<Integer> a = new ArrayList<Integer>(List.of(1,2,3,4,5,6));
		System.out.println(a);
		XSSFSheet sheet1 = workbook.getSheetAt(0);
		XSSFRow row = sheet1.getRow(2);
		XSSFCell cell = row.getCell(3);
		cell.setCellValueImpl(500.5);
		FileOutputStream out = new FileOutputStream("C:\\Users\\v-bbharath\\Downloads\\download.xlsx");
		workbook.write(out);
		System.out.println("hello");
	}

}
