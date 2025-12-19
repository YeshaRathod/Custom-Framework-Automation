package com.po;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.framework.AssertUtils;
import com.framework.SeleniumActions;
import com.framework.WebBased;

public class LoginPage extends SeleniumActions {
	
	AssertUtils assertUtils = new AssertUtils();
	
	public LoginPage() {
		PageFactory.initElements(getDriver(), this);
	}
	
	public static boolean loginSuccess = false;
	
	@FindBy(css = "a[title = 'My Account']")
	private WebElement myAccountLink;
	
	@FindBy(linkText = "Login")
	private WebElement loginLink;
	
	@FindBy(id = "input-email")
	private WebElement enterEmail;
	
	@FindBy(id = "input-password")
	private WebElement enterPassword;
	
	@FindBy(css = "input[value = 'Login']")
	private WebElement loginButton;
	
	@FindBy(css = "a[title='My Account']")
	private WebElement myAccoundDropdown;
	
	@FindBy(linkText = "Logout")
	private WebElement logoutButton;
	
	@FindBy(linkText = "Continue")
	private WebElement continueButtonForLogOut;
	
	public void clickOnMyAccountLink() {
		clickOnElement(myAccountLink);  
	}
	
	public void clickOnLoginLink() {
		clickOnElement(loginLink);
	}
	
	public void verifyLoginPage() {
		Assert.assertEquals(getDriver().getTitle(), "Account Login");
	}
	
	public void enterEmail(String email) {
		enterTextInTextbox(enterEmail, email);
	}
	
	public void enterPassword(String password) {
		enterTextInTextbox(enterPassword, password);
	}
	
	public void clickOnLoginButton() {
		clickOnElement(loginButton);
	}
	
	public void verifyUserLoggedIn() {
//		System.out.println(getDriver().getTitle());
//		WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.titleIs("My Account"));
		try {
			assertUtils.verifyPageUsingTitle("My Account");
			loginSuccess = true;
		}
		catch (Exception e) {
			System.out.println("Login fails");
		}
	}
		
	public void clickOnMyAccountDropdown() {
		clickOnElement(myAccoundDropdown);
	}
	
	public void verifyLoggedOut() {
		clickOnElement(logoutButton);
		clickOnElement(continueButtonForLogOut);
		assertUtils.verifyPageUsingTitle("Your Store");
	}
	
	
}