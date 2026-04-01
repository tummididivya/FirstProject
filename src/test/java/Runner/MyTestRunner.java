package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions
(
		features="src/test/java/Feature",
		glue="stepDefinition",
		plugin= {"pretty","html/target/TestReport.html"},
		monochrome = true
)


public class MyTestRunner extends AbstractTestNGCucumberTests {
	
}



	
