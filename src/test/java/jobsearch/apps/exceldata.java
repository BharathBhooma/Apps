package jobsearch.apps;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class exceldata {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		FileInputStream fis = new FileInputStream("C:\\Users\\v-bbharath\\OneDrive - Microsoft\\Desktop\\Book.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet1 = workbook.getSheetAt(0);
		int sheets = workbook.getNumberOfSheets();
		System.out.println(sheets);
		for(int i=0;i<sheets;i++)
		{
		if(workbook.getSheetName(i).equalsIgnoreCase("Sheet1"))
		{
			
		
			XSSFSheet sheet = workbook.getSheetAt(i);
			System.out.println(sheet);
			XSSFRow row = sheet.getRow(0);
		System.out.println(row.getCell(1));
	int k =sheet.getLastRowNum();
//	System.out.println(k);
			}
		
		
		
	}
		for(int i=0;i<=11;i++) {
			for(int j=0;j<=3;j++) {
				
				XSSFRow row = sheet1.getRow(i);
			
				System.out.print(row.getCell(j)+" ");
				//System.out.println();
			}
			System.out.println(" ");
			
		}
		//System.out.println(sheet1.get);
		//System.out.println(sheet1.getLastRowNum());
}
}
