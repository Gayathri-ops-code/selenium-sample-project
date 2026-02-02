package hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;
import utils.ScreenshotUtil;

public class Hooks {
	
	public static WebDriver driver;
	//byte[] screenshot;
	
	@Before
	public void setUp() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
//		ConfigReader.loadConfig();
//		driver.get(ConfigReader.get("url"));
	}
	
	@After
	public void tearDown(Scenario scenario) {
		System.out.println("Scenario status: " + scenario.getStatus());
	    System.out.println("Scenario failed?: " + scenario.isFailed());
	    System.out.println("Driver in @After: " + driver);

	    if (scenario.isFailed()) {

	        try {
	            byte[] screenshot =
	                    ((TakesScreenshot) driver)
	                            .getScreenshotAs(OutputType.BYTES);

	            scenario.attach(screenshot, "image/png", "Failure Screenshot");

	            System.out.println("Screenshot captured successfully");

	        } catch (Exception e) {
	            System.out.println("Screenshot capture failed: " + e.getMessage());
	        }
	    }
		if(driver!=null)
			driver.quit();
	}

}
