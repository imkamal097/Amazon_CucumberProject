package TestRunner;

import org.testng.annotations.Listeners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(features = {"src\\test\\java\\Features"},
glue= "stepdef",
plugin = {"pretty","html:target/htmlreports/report.html"}
)
@Listeners(TestRunner.Custom_Listener.class)
public class runner extends AbstractTestNGCucumberTests{
	
	
	
	
}


