package srelated.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverInitialization {

	public WebDriver driver;
	
	public WebDriver driver() {
		
		driver=new ChromeDriver();
		
		return driver;
	}
}
