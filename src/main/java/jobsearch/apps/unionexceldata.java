package jobsearch.apps;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class unionexceldata {
	

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.edge.driver", "C:\\Users\\v-bbharath\\Downloads\\edgedriver_win64 (2)\\msedgedriver.exe");
		EdgeDriver driver = new EdgeDriver();
		driver.get("file:///C:/Users/v-bbharath/Downloads/Failed_automated_test_report_20251118_012831.html");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("(//div[@class='metric-value'])[1]")).getText();
		List<WebElement> titles = driver.findElements(By.xpath("//div[@class='test-header']/h3"));
		List<WebElement> status = driver.findElements(By.xpath("//p/span"));
		List<WebElement> links = driver.findElements(By.xpath("//p/a"));
		
		
			
			XSSFWorkbook workbook = new XSSFWorkbook();
			
			XSSFSheet sheet = workbook.createSheet("Test Data");
			XSSFRow row = sheet.createRow(0);
			row.createCell(0).setCellValue("Title");
			row.createCell(1).setCellValue("Status");
			row.createCell(2).setCellValue("link");
			for(int i=0;i<links.size();i++) {
				String tit =titles.get(i).getText().split(" ")[1].replace(".md", "");	
				String sta =status.get(i).getText();
				String lin= links.get(i).getText();
		XSSFRow row2 = sheet.createRow(i + 1);
		row2.createCell(0).setCellValue(tit);
		row2.createCell(1).setCellValue(sta);
		row2.createCell(2).setCellValue(lin);
		
	}
			FileOutputStream fos = new FileOutputStream("C:\\Users\\v-bbharath\\OneDrive - Microsoft\\Desktop\\union team.xlsx");
			workbook.write(fos);
			fos.close();
			workbook.close();
			System.out.println("done");
		}
	
	
		
	}	
			
		



	

