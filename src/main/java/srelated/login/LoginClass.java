package srelated.login;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import srelated.util.ConfigProperties;
import srelated.util.ExcelRelated;

public class LoginClass {
	
	public WebDriver driver;
	
	public LoginClass(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void loginMethod(String username,String password) throws IOException {
		System.out.print(username+"-"+password);
		
		System.out.print("browser"+ConfigProperties.configproperties("url"));
		//ExcelRelated ex = new ExcelRelated();
		//String value = ex.readData("Login", 1, 0);
		
        String excel=ExcelRelated.readData("login", 1, 0);
		System.out.println(excel);

	}

}
