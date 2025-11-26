package jobsearch.apps;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class naukariapp {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
				// TODO Auto-generated method stub
				System.setProperty("webdriver.edge.driver", "C:\\Users\\v-bbharath\\Downloads\\edgedriver_win64 (2)\\msedgedriver.exe");
				
				EdgeOptions options = new EdgeOptions();
				options.addArguments("--inprivate");
				EdgeDriver driver = new EdgeDriver(options);
				driver.get("https://www.naukri.com/mnjuser/homepage");
				
				driver.manage().window().maximize();
				driver.findElement(By.cssSelector("#usernameField")).sendKeys("bharath.bhooma@gmail.com");
				driver.findElement(By.cssSelector("#passwordField")).sendKeys("bharath17");
				driver.findElement(By.xpath("//button[@type='submit'][1]")).click();
				Thread.sleep(2000);
				driver.findElement(By.linkText("View profile")).click();
				JavascriptExecutor js = (JavascriptExecutor) driver;
				//driver.executeScript("arguments[0].scrollIntoView",driver.findElement(By.xpath("(//span[@class='edit icon'])[1]")));
				Thread.sleep(2000);
				js.executeScript("window.scrollBy(0,100)");
				driver.findElement(By.xpath("(//span[@class='edit icon'])[1]")).click();
				driver.findElement(By.cssSelector(".resumeHeadlineTxt.materialize-textarea")).click();
				driver.findElement(By.cssSelector(".resumeHeadlineTxt.materialize-textarea")).sendKeys(Keys.BACK_SPACE);
				driver.findElement(By.cssSelector(".resumeHeadlineTxt.materialize-textarea")).sendKeys(".");
				driver.findElement(By.xpath("(//button[@type='submit'])[2]")).click();
				
				//document.querySelector('').scrollIntoView({ behavior: 'smooth' });
				
				
				
			}

		

	

}
