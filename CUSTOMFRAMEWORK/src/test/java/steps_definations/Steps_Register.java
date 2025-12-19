package steps_definations;

import com.po.RegisterPage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Steps_Register {

	RegisterPage registerPage = new RegisterPage();

	@When("user click on register")
	public void user_click_on_register() {
		registerPage.clickOnRegister();
	}

	@Then("verify that registration page should opened")
	public void verify_that_registration_page_should_opened() {
		registerPage.verifyRegistrationPage();
	}

	@Then("user enter firstname {string}")
	public void user_enter_firstname(String firstName) {
		registerPage.enterFirstName(firstName);
	}

	@Then("user enter lastname {string}")
	public void user_enter_lastname(String lastName) {
		registerPage.enterLastName(lastName);
	}

	@Then("user enter telephone number {string}")
	public void user_enter_telephone_number(String telephoneNumber) {
		registerPage.enterTelephoneNumber(telephoneNumber);
	}

	@Then("user enter password for registration {string}")
	public void user_enter_password_for_registration(String password) {
		registerPage.password(password);
	}

	@Then("user enter confirm password {string}")
	public void user_enter_confirm_password(String passwordConfirm) {
		registerPage.passwordConfirm(passwordConfirm);
	}

	@Then("user agree to privacy policy")
	public void user_agree_to_privacy_policy() {
		registerPage.agreePrivacyPolicy();
	}

	@When("user click on continue button")
	public void user_click_on_continue_button() {
		registerPage.clickOnContinueButton();
	}

	@Then("verify account created page opens")
	public void verify_account_created_page_opens() {
		registerPage.verifyAccountCreatePage();
	}

	@Then("user again click on continue button")
	public void user_again_click_on_continue_button() {
		registerPage.secondContinueButton();
	}

	@Then("verify account should created successfully")
	public void verify_account_should_created_successfully() {
		registerPage.verifyAccountCreated();
	}
}
