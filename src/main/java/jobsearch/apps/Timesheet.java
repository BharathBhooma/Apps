package jobsearch.apps;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.math.BigDecimal;


public class Timesheet {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.edge.driver", "C:\\Users\\v-bbharath\\Downloads\\edgedriver_win64 (2)\\msedgedriver.exe");
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://www.ultimatix.net");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		System.out.println(driver.findElement(By.id("ultimatix-image")).getText());
		driver.findElement(By.id("form1")).sendKeys("2299517");
		driver.findElement(By.id("proceed-button")).click();
		driver.findElement(By.id("easyAuth-btn")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement hamb = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("menu-icon")));
		hamb.click();
		 driver.findElement(By.xpath("(//a[text()='Timesheet Entry'])[3]")).click();
		Set<String> windows = driver.getWindowHandles();
		Iterator <String> it =windows.iterator();
		String ParentId = it.next();
		String childID = it.next();
		driver.switchTo().window(childID);
	 WebElement efforts = driver.findElement(By.id("effortAssign01"));
	 efforts.clear();
	 efforts.sendKeys("9");
	 JavascriptExecutor js =  (JavascriptExecutor) driver;
	 js.executeScript("window.scrollBy(0,500)");
	 Thread.sleep(1000);
	 js.executeScript("window.scrollBy(0,-500)");
	 driver.findElement(By.xpath(("(//input[@class='button buttonClass'])[2]"))).click();
	WebElement successfull = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Timesheet Saved Successfully']")));
	System.out.println(successfull.getText());
		
		
	
		}
		
	}

