package stepdef;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import Commonmethods.Driver;
import POM.Second;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ThreeProduct {
	static WebDriver dr;
	 Second s ;
	@Given("launch the browser")
	public void launch_the_browser() {
		dr=Driver.Driverlaunch("https://www.amazon.in/");
		s=new Second(dr);
	}

	@When("enter the {string}")
	public void enter_the(String string) {
		 dr.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys(string,Keys.ENTER);
	}

	@Then("assert the {string} by productid")
	public void assert_the_by_productid(String string) {
			if(string.equals("watches")) {
				
				s.clickwatch();
		    }
		    else if(string.equals("shoes")){
		    	s.clickshoe();
		    }
		    else if(string.equals("laptop")){
		    	s.clicklaptop();
		    }
		}

	@Then("Validate it with productname")
	public void validate_it_with_productname() {
	    String str=s.getProductName();
	    assertEquals(str, dr.findElement(By.xpath("//span[@id='productTitle']")).getText());
	    dr.quit();
	}
}
