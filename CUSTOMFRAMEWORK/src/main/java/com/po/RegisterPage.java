package com.po;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.framework.AssertUtils;
import com.framework.SeleniumActions;

public class RegisterPage extends SeleniumActions {

	AssertUtils assertUtils = new AssertUtils();

	public RegisterPage() {
		PageFactory.initElements(getDriver(), this);
	}

	@FindBy(linkText = "Register")
	private WebElement registerLink;

	@FindBy(id = "input-firstname")
	private WebElement enterFirstName;

	@FindBy(id = "input-lastname")
	private WebElement enterLastName;

	@FindBy(id = "input-email")
	private WebElement enterEmail;

	@FindBy(id = "input-telephone")
	private WebElement enterTelephoneNumber;

	@FindBy(id = "input-password")
	private WebElement enterPassword;

	@FindBy(id = "input-confirm")
	private WebElement enterPasswordConfirm;

	@FindBy(css = "input[type='checkbox']")
	private WebElement agreePrivacyPolicy;

	@FindBy(css = "input[value='Continue']")
	private WebElement continueButton;

	@FindBy(css = "a[class='btn btn-primary']")
	private WebElement secondContinueButton;

	public void clickOnRegister() {
		clickOnElement(registerLink);
	}

	public void verifyRegistrationPage() {
		assertUtils.verifyPageUsingTitle("Register Account");
	}

	public void enterFirstName(String firstName) {
		enterTextInTextbox(enterFirstName, firstName);
	}

	public void enterLastName(String lastName) {
		enterTextInTextbox(enterLastName, lastName);
	}

	public void enterTelephoneNumber(String telephoneNumber) {
		enterTextInTextbox(enterTelephoneNumber, telephoneNumber);
	}

	public void password(String password) {
		enterTextInTextbox(enterPassword, password);
	}

	public void passwordConfirm(String passwordConfirm) {
		enterTextInTextbox(enterPasswordConfirm, passwordConfirm);

	}

	public void agreePrivacyPolicy() {
		clickOnElement(agreePrivacyPolicy);
	}

	public void clickOnContinueButton() {
		clickOnElement(continueButton);
	}

	public void verifyAccountCreatePage() {
//		WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.titleIs("Your Account Has Been Created!"));
		assertUtils.verifyPageUsingTitle("Your Account Has Been Created!");
	}

	public void secondContinueButton() {
		clickOnElement(secondContinueButton);
	}

	public void verifyAccountCreated() {
		assertUtils.verifyPageUsingTitle("My Account");
	}

}
