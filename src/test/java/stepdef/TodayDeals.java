package stepdef;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Commonmethods.Driver;
import POM.First;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;



public class TodayDeals{
	static WebDriver dr;
	   First f ;
	@Given("Launch the URL")
	public void launch_the_url() {
		dr=Driver.Driverlaunch("https://www.amazon.in/");
		f=new First(dr);
	}

	@Then("Assert the title and URL of the Page")
	public void assert_the_title_and_url_of_the_page() {
		
	  assertEquals("https://www.amazon.in/", dr.getCurrentUrl());
	}

	@When("Click on the Today's Deal")
	public void click_on_the_today_s_deal()  {
		 assertEquals("Today's Deals",f.clicktodaysale());
	}

	@Then("Assert the Page Contains title as Deals")
	public void assert_the_page_contains_title_as_deals() {
		
      assertEquals("Amazon.in - Deals",dr.getTitle());
	}

	@When("Click on the first Item of the Today's Deals")
	public void click_on_the_first_item_of_the_today_s_deals() {
		dr.findElement(By.xpath("//div[@data-testid='virtuoso-item-list']//div[@class='GridRow-module__container_q6XsDi4clqdE6jhYFSBW']//div[@data-test-index='0']")).click();
	}

	@Then("Assert the Product Name_One")
	public void assert_the_product_name_one() throws InterruptedException {
		
		assertEquals(dr.findElement(By.xpath("//span[@id='productTitle']")).getText(), f.clickProduct());
	}

	@Then("Go back to Deals Page and click on the second item")
	public void go_back_to_deals_page_and_click_on_the_second_item() {
	 dr.navigate().back();
	 dr.findElement(By.xpath("//div[@data-testid='virtuoso-item-list']//div[@class='GridRow-module__container_q6XsDi4clqdE6jhYFSBW']//div[@data-test-index='1']")).click();
	    
	}

	@When("Assert the Product Name_Two")
	public void assert_the_product_name_two() {
		
	    assertEquals(dr.findElement(By.xpath("//span[@id='productTitle']")).getText(),f.clicksecond());
	}	

	@Then("Close the browser")
	public void close_the_browser() {
	   dr.quit();
	}









}
