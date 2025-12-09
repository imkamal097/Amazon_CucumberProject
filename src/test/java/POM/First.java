package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class First {

     WebDriver dr;   // <-- NOT static

    public First(WebDriver dr) {
        this.dr = dr;
        PageFactory.initElements(dr, this);
    }
    
    
    public String clicktodaysale()  {
         dr.findElement(By.xpath("//ul[@class='nav-ul']//li[6]")).click();
         String s=dr.findElement(By.xpath("//ul[@class='nav-ul']//li[6]")).getText();
         return s;
    }
    public String clickProduct() throws InterruptedException {
    	
    	
    	String s=dr.findElement(By.xpath("//span[@id=\"productTitle\"]")).getText();
    	System.out.println("Element: "+s);
    	return s;
    }
    public String clicksecond() {
    	System.out.println("title :"+dr.getTitle());
    	String s=dr.findElement(By.xpath("//span[@id='productTitle']")).getText();
    	System.out.println("Element: "+s);
       return s;
    }
}
