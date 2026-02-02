package runners;

import io.cucumber.testng.CucumberOptions;

import org.testng.annotations.Test;

import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(
		features = "src/test/resources/features",
		glue = {"stepdefinitions", "hooks"},
		plugin = {"pretty", "html:target/cucumber-report.html"},
		monochrome = true)

public class TestRunner extends AbstractTestNGCucumberTests {
	
	

}
