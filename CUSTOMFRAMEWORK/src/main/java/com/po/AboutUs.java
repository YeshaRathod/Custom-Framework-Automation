package com.po;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.framework.WebBased;

public class AboutUs extends WebBased{

	public AboutUs() {
		PageFactory.initElements(getDriver(), this);
	}
	
	@FindBy(linkText = "About Us")
	private WebElement aboutUSLink;
	
	public void clickOnAboutUSLink() {
		aboutUSLink.click();
	}
	
	public void verifyAboutUsPage() {
		Assert.assertEquals(getDriver().getTitle(), "About Us");
	}
}
