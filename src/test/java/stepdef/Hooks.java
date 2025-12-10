package stepdef;

import org.openqa.selenium.WebDriver;

import Commonmethods.Driver;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
static WebDriver dr;

	@Before
public void launch() {
		
		
  System.out.println("in before hooks");
}
@After
public void close() {
	System.out.println("in after hooks");
}
}
