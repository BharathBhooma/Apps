package IRCTC;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class main {

	public static void main (String[] args) {
		WebDriver driver;
		System.setProperty("webdriver.edge.driver", "C:\\Users\\v-bbharath\\Downloads\\edgedriver_win64 (2)\\msedgedriver.exe");
		EdgeOptions options = new EdgeOptions();
		options.addArguments("--inprivate");
		driver = new EdgeDriver(options);
		driver.manage().window().maximize();
		login run = new login(driver);
		run.Go();
		driver.switchTo().alert().accept();
		
	}
}
