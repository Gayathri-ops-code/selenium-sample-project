package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;

@Listeners(listeners.TestListener.class)
public class BaseTest {
	
	public WebDriver driver;
	
	@BeforeMethod
	public void driverSetup() {
		driver = new ChromeDriver();
	}
	
	@AfterMethod(alwaysRun=true)
	public void driverQuit() {
		if(driver!=null)
		driver.quit();
	}

}
