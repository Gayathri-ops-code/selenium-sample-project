package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.ConfigReader;

import hooks.Hooks;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GooglePage {
	
//	WebDriver driver;
	WebDriverWait wait;
	Logger log = LogManager.getLogger(GooglePage.class);
	
	WebDriver driver = Hooks.driver;	
	
	By searchBox = By.name("q");
	By signinButton = By.xpath("//a[text()=' Signup / Login']");
	
	public void openGoogle() {
		ConfigReader.loadConfig();
		driver.get(ConfigReader.get("url"));
//		driver.get("https://www.google.com");
	}
	
	public void clickLogin() {
		driver.findElement(signinButton).click();
	}
	
	public void SearchText(String text) {
		driver.findElement(searchBox).sendKeys(text + Keys.ENTER);		
	}
	
	public String GetTitle() {
		log.info("The page title is " + driver.getTitle());
		return driver.getTitle();
	}
	
	public String validateLoginPage() {
		return driver.getPageSource();		
	}

}
