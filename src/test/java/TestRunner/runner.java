package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(features = {"src\\test\\java\\Features\\Scenario2.feature"},
glue= "stepdef",
plugin = {"pretty","html:target/htmlreports/report.html"}
)
public class runner extends AbstractTestNGCucumberTests{
	
	
	
	
}


