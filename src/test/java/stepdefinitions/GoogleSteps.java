package stepdefinitions;

import org.testng.Assert;

import base.BaseTest;
import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.GooglePage;

public class GoogleSteps {
	
	GooglePage googlePage = new GooglePage();
	GoogleSteps googleSteps;
	
	@Given("I open the application")
	public void i_open_the_application() {		
		googlePage.openGoogle();
	}
	
	@When("I click on Login button")
	public void i_click_on_Login_button() {
		googlePage.clickLogin();
	}
	
	@Then("login page should be displayed")
	public void login_page_should_be_displayed() {
		if(!googlePage.validateLoginPage().contains("Login to your account"))
				Assert.fail("Login or signup page not displayed");
	}
	
}
