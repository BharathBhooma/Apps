package jobsearch.apps;

import java.net.CookieManager;
import java.time.Duration;

import org.openqa.selenium.By;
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
		/*driver.get("https://www.office.com/");
	//	driver.navigate().refresh();
        Thread.sleep(5000);
        try {
            driver.findElement(By.xpath("//span[contains(text(),'Outlook')]"));
            System.out.println("Logged in using saved cookies!");
            return;
        } catch (Exception e) {
            System.out.println("Cookies invalid or expired → logging in manually...");
        }

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		try {
		driver.findElement(By.xpath("//a[@aria-label='Sign in']")).click();
		}
		catch (NoSuchElementException c) {
			driver.findElement(By.linkText("Sign in")).click();
		}
	//	Thread.sleep(2000);
		WebElement b =	driver.findElement(By.id("i0116"));
		System.out.println(b.getAttribute("placeholder"));
		b.sendKeys("ofclens3@outlook.com");
		
		driver.findElement(By.id("idSIButton9")).click();
	//	Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Use your password']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));		 
		WebElement pwd = wait.until(ExpectedConditions.visibilityOfElementLocated( By.xpath("//input[@name='passwd']")));
		pwd.sendKeys("capture1234");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.findElement(By.xpath("(//button[@type='button'])[2]")).click();
		*/
        System.out.println(driver.getTitle());
		
	}

}
