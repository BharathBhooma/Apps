package jobsearch.apps;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class exceldata {

    public static void main(String[] args) throws IOException {
        // Make sure this points to an actual Excel file
        FileInputStream fis = new FileInputStream("C:\\Users\\v-bbharath\\OneDrive - Microsoft\\Desktop\\download.xlsx");

        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheetAt(0);
        System.out.println(sheet);

        workbook.close();
        fis.close();
    }
}
