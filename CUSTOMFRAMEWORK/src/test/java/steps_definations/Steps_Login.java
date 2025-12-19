package steps_definations;

import com.po.LoginPage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Steps_Login {

	LoginPage loginPage = new LoginPage();

	@When("user click on my account link")
	public void user_click_on_my_account_link() {
		loginPage.clickOnMyAccountLink();
	}

	@When("user click on login link")
	public void user_click_on_login_link() {
		loginPage.clickOnLoginLink();
	}

	@Then("verify that login page should be opened")
	public void verify_that_login_page_should_be_opened() {
		loginPage.verifyLoginPage();
	}

	@When("user enter email {string}")
	public void user_enter_email(String email) {
		loginPage.enterEmail(email);
	}

	@When("user enter password {string}")
	public void user_enter_password(String password) {
		loginPage.enterPassword(password);
	}

	@When("user click on login button")
	public void user_click_on_login_button() {
		loginPage.clickOnLoginButton();
	}

	@Then("verify that user is logged in successfully")
	public void verify_that_user_is_logged_in_successfully() {
		loginPage.verifyUserLoggedIn();
	}

	@Then("user click on my account dropdown")
	public void user_click_on_my_account_dropdown() {
		if (LoginPage.loginSuccess == false) {
			System.out.println("logged in fails so skipping this click on my account dropdown");
		} else {
			loginPage.clickOnMyAccountDropdown();
		}
	}

	@Then("user click on logout button")
	public void user_click_on_logout_button() {
		if (LoginPage.loginSuccess == false) {
			System.out.println("logged in fails so skipping this click on my account dropdown");
		} else {
			loginPage.verifyLoggedOut();
		}
	}

	@Then("verify user is logged out successfully")
	public void verify_user_is_logged_out_successfully() {
		
	}

}
