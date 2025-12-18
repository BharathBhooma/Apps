package jobsearch.apps;

import java.net.CookieManager;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class loginsetup {

 public static void main(String [] args) throws InterruptedException {
	 System.setProperty("webdriver.edge.driver", "C:\\Users\\v-bbharath\\Downloads\\edgedriver_win64 (2)\\msedgedriver.exe");
	 EdgeOptions options = new EdgeOptions();
	 
	 options.setExperimentalOption("debuggerAddress", "localhost:9292");
	 options.addArguments("--inprivate");
		EdgeDriver driver = new EdgeDriver(options);
	//	driver.get("https://office.visualstudio.com/Office/_build?definitionId=24105&_a=summary");
		System.out.println(driver.getTitle());
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.xpath("(//a[contains(text(),'#16.0.')])[1]")).click();
		driver.findElement(By.xpath("//span[text()='Extensions']")).click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript(, args)
		
	}

 }
