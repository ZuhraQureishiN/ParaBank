package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/feature",
		glue = "stepdefinitions",
		monochrome = true
		
		)

public class TestRunner extends AbstractTestNGCucumberTests {
	

}
