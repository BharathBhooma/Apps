package jobsearch.apps;

import java.text.SimpleDateFormat;
import java.util.Calendar;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class ticket {

	public static String target_time= "03:45:00";
	public static void main(String[] args) {
			// TODO Auto-generated method stub
/*		System.setProperty("webdriver.edge.driver", "C:\\Users\\v-bbharath\\Downloads\\edgedriver_win64 (2)\\msedgedriver.exe");
			 EdgeOptions options = new EdgeOptions();
			 options.setExperimentalOption("debuggerAddress", "localhost:9292");
			// options.addArguments("--inprivate");
				EdgeDriver driver = new EdgeDriver(options);
				System.out.println(driver.getTitle());
				driver.manage().window().maximize();
*/				
		Calendar cal =  Calendar.getInstance();
		SimpleDateFormat sdf = new SimpleDateFormat("hh:mm:ss");
	//	System.out.println(sdf.format(cal.getTime()));
		String current_time=sdf.format(cal.getTime());
		System.out.println(target_time);
		System.out.println(current_time);
		int a = Integer.parseInt(current_time);
		int b= Integer.parseInt(target_time);
		
	
	
		
		

}
}
