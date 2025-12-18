package jobsearch.apps;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Snippet {
	public static void main(String[] args) throws InterruptedException {
			// TODO Auto-generated method stub
		System.setProperty("webdriver.edge.driver", "C:\\Users\\v-bbharath\\Downloads\\edgedriver_win64 (2)\\msedgedriver.exe");
			 EdgeOptions options = new EdgeOptions(); 
			 options.setExperimentalOption("debuggerAddress", "localhost:9292");
			 EdgeDriver driver = new EdgeDriver(options);
			 System.out.println(driver.getTitle());
			 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement search=	 driver.findElement(By.xpath("(//input[@role='searchbox'])[1]"));
		search.click();
		search.sendKeys("Guntur");
		//driver.findElement(By.cssSelector(".ng-tns-c68-8.ui-autocomplete.ui-widget")).click();
		Thread.sleep(500);
		Actions actions = new Actions(driver);
		actions.sendKeys(Keys.ARROW_DOWN)
		
		
				 }
			 }

	


