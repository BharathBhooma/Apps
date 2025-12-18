package IRCTC;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class login extends compo {

	public login(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}

	public void Go() {
		driver.get("https://www.irctc.co.in/nget/train-search");
	}
}
