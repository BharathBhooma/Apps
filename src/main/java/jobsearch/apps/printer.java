package jobsearch.apps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;

public class printer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 System.setProperty("webdriver.edge.driver", "C:\\Users\\v-bbharath\\Downloads\\edgedriver_win64 (2)\\msedgedriver.exe");
		 EdgeOptions options = new EdgeOptions();
		 options.addArguments("--inprivate");
		 EdgeDriver driver = new EdgeDriver(options);
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://onedrive.live.com/login");
		 driver.findElement(By.id("emailTextInput")).sendKeys("officeunion@universalprinttest.onmicrosoft.com");
		 driver.findElement(By.id("nextButton")).click();
		 driver.findElement(By.id("i0118")).sendKeys("Print@1335");
		 driver.findElement(By.id("idSIButton9")).click();
		 driver.findElement(By.id("idBtn_Back")).click();
		 driver.findElement(By.xpath("//span[contains(text(),'My files')]")).click();
		 driver.findElement(By.id("id__5")).click();
		 
		 Actions a = new Actions(driver);
		 a.sendKeys(Keys.PAGE_DOWN).perform();
		 
		 
		 
	}

}
