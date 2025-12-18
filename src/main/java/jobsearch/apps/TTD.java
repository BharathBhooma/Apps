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

public class TTD {
	public static String s = "6/11";
	public static String Date = String.format("(//td[@id='%s'])[2]", s);
	
	
	
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
	System.setProperty("webdriver.edge.driver", "C:\\Users\\v-bbharath\\Downloads\\edgedriver_win64 (2)\\msedgedriver.exe");
		 EdgeOptions options = new EdgeOptions(); 
		 options.setExperimentalOption("debuggerAddress", "localhost:9292");
		// options.addArguments("--inprivate");
			EdgeDriver driver = new EdgeDriver(options);
			System.out.println(driver.getTitle());
	/*		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement dropdown = driver.findElement(By.xpath("//span[text()='Online Services']"));
			dropdown.click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//span[text()='Special Entry Darshan (Ammavari Temple)']")).click();
			driver.findElement(By.xpath(Date)).click();
			Thread.sleep(300);
			//System.out.println(Date);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			By scroll = By.xpath("//input[@value='1']");
	while(true) {
				try {
					WebElement dropdown2=	driver.findElement(scroll);
		if(dropdown2.isDisplayed()) {
			js.executeScript("arguments[0].scrollIntoView(true);", dropdown2);
			Thread.sleep(300);
			dropdown2.click();
			break;
		}
				}
		catch(Exception E) {
			System.out.println("not found");
		}
				  js.executeScript("window.scrollBy(0, 500);");
				    Thread.sleep(500);
	}
	WebElement select = driver.findElement(By.xpath("//li[text()='5']"));
	select.click();
	driver.findElement(By.xpath("//div[text()='4:00 pm']")).click();
	Thread.sleep(500);
	Actions a = new Actions(driver);
	js.executeScript("window.scrollBy(0,500)");
	Thread.sleep(500);
	driver.findElement(By.xpath("//button[text()='Continue']")).click();
	a.keyDown(Keys.PAGE_DOWN).perform(); 
	String [] names = {"Bhooma Bharath", "Goduri Varun", "Dasari Trinath", "Gurrala Venkata Tirumala Gangadhar Rao", "K Sudheer"};
	int age [] = {25,27,26,27,27};
	String Gen [] = {"Male", "Male", "Male", "Male", "Male"};
	String Number [] = {"900027447901","592129891996","892322560983","575839506360", "378830174747"};
	
	List <WebElement> namedata = driver.findElements(By.xpath("//input[@label='Name']"));
	List <WebElement> agedata = driver.findElements(By.xpath("//input[@label='Age']"));
	List<WebElement> GenderData = driver.findElements(By.xpath("//input[@label='Gender']"));
	List <WebElement> IDProof = driver.findElements(By.xpath("//input[@label='Photo ID Proof']"));
	List <WebElement> IDnumber = driver.findElements(By.xpath("//input[@label='Photo Id Number']"));
	 for(int i=0;i<names.length;i++) {
		namedata.get(i).sendKeys(names[i]);
		agedata.get(i).sendKeys(String.valueOf(age[i]));
		GenderData.get(i).click();
		driver.findElement(By.xpath("//li[text()='" + Gen[i] + "']")).click();
		IDProof.get(i).click();
		Thread.sleep(200);
		 driver.findElement(By.xpath("//li[text()='Aadhaar Card']")).click();
		 IDnumber.get(i).sendKeys(Number[i]);
	 }
	}
}
	 /* driver.findElement(By.xpath("//button[text()='Continue']")).click();
	 a.keyDown(Keys.PAGE_DOWN);
	 driver.findElement(By.xpath("//button[text()='Pay Now']")).click();
	 driver.findElement(By.xpath("//div[text()='Generate']")).click();
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	 wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".css-1uitdw2")));
		}	
		}

*/
	}
}

