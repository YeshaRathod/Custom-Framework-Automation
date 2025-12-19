package com.framework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebBased {
	
	private static WebDriver driver;
	
	public void createDriver(String browserName) {
		
		if(browserName.toLowerCase().contains("chrome")) {
			driver = new ChromeDriver();
		}else if(browserName.toLowerCase().contains("firefox")) {
			driver = new FirefoxDriver();
		}else if(browserName.toLowerCase().contains("edge")) {
			driver = new EdgeDriver();
		}else {
			System.out.println("Please enter valid browser");
		}
	}
	
	public static WebDriver getDriver() {
		return driver;
	}
	
	public void enterURL(String URL) {
		getDriver().manage().window().maximize();			
		getDriver().get(URL);
	}
	
	public void closeBroswer() {
		getDriver().quit();
	}
	
	//encapsulation, inheritance used in my custom framework
	


}
