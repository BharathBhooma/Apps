package IRCTC;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class compo {

	WebDriver driver;
	public compo(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void Wait() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
	}
}
