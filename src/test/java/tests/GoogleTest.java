package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.GooglePage;

public class GoogleTest extends BaseTest {
	
	
	@Test
	public void VerifyPage() {		
		GooglePage googlePage = new GooglePage();
		googlePage.SearchText("Selenium");
		//Assert.assertEquals(googlePage.GetTitle(), "Ultimatix", "Error");
		System.out.println(googlePage.GetTitle());
	}
	
	

}
