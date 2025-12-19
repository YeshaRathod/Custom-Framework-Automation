package com.framework;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class SeleniumActions extends WebBased{

	public SeleniumActions(){
		PageFactory.initElements(getDriver(), this);
	}
	
	public void clickOnElement(WebElement element) {
		element.click();
	}
	
	public void enterTextInTextbox(WebElement element, String text) {
		element.click();
		element.clear();
		element.sendKeys(text);
	}
}

//git hub 