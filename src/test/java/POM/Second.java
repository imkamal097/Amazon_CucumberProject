package POM;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Second {
	   WebDriver dr;   

	    public Second(WebDriver dr) {
	        this.dr = dr;
	        PageFactory.initElements(dr, this);
	    }
	    
	    public void clickwatchh() {
	    	dr.findElement(By.xpath("//div[@cel_widget_id='MAIN-SEARCH_RESULTS-4']//div[@class='s-image-padding']")).click();
	    }
	    public void clickshoee() {
	    	dr.findElement(By.xpath("//div[@cel_widget_id='MAIN-SEARCH_RESULTS-3']//div[@class='s-image-padding']")).click();
	    }
	    public void clicklaptopp() {
	    	dr.findElement(By.xpath("//div[@cel_widget_id='MAIN-SEARCH_RESULTS-3']//div[@class='aok-relative']")).click();
	    }


		public String getProductName() {
			WebDriverWait wait = new WebDriverWait(dr, Duration.ofSeconds(0));
		    
	          Set<String> handles = dr.getWindowHandles();
   
	          if(handles.size() > 1) {
	              Iterator<String> it = handles.iterator();
	              String parent = it.next();
	              String child = it.next();
	              dr.switchTo().window(child);
	          }

	          WebElement ProductName = wait.until(
	              ExpectedConditions.visibilityOfElementLocated(By.id("productTitle"))
	          );
	          return ProductName.getText();
			
		}
	    
}
