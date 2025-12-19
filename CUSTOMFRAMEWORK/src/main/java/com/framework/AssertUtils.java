package com.framework;

import org.junit.Assert;
import org.openqa.selenium.support.PageFactory;

public class AssertUtils extends WebBased{

	public AssertUtils() {
		PageFactory.initElements(getDriver(), this);
	}
	
	public void verifyPageUsingTitle(String expected) {
		Assert.assertEquals(getDriver().getTitle(), expected);
	}
	
}
