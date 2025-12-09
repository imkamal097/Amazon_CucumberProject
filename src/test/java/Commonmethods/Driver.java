package Commonmethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Driver {
	
	
	static WebDriver dr;
	
	
	public static WebDriver Driverlaunch(String url) {
		dr=new ChromeDriver();
		dr.get(url);
		dr.manage().window().maximize();
		return dr;
	}
}
