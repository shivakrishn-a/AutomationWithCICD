package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/java/runners", glue = "stepdefinitions.StepDefinitions", monochrome = true, tags= "Regression", plugin = {
		"html:target/cucum,ber.html" })
public class TestNgRunner extends AbstractTestNGCucumberTests{

}
