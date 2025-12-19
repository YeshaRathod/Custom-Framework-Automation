package com.po;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.framework.WebBased;

public class ContactUsPage extends WebBased {

	public ContactUsPage() {
		PageFactory.initElements(getDriver(), this);
	}
	
	@FindBy(linkText = "Contact Us")
	private WebElement contactUs;
	
	@FindBy(id = "input-enquiry")
	private WebElement enterEnquiry;
	
	@FindBy(css = "input[value='Submit']")
	private WebElement submitButton;
	
	public void clickOnContactUsLink() {
		contactUs.click();
	}
	
	public void verifyContactUsPage() {
		Assert.assertEquals(getDriver().getTitle(), "Contact Us");
	}
	
	public void fillEnquiry(String enquiryText) {
		enterEnquiry.sendKeys(enquiryText);
	}
	
	public void submitContactUsForm() {
		submitButton.click();
	}
	
}
