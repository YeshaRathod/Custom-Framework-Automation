package steps_definations;

import com.po.ContactUsPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class Steps_ContactUs {
	
	ContactUsPage contactUsPage = new ContactUsPage();
	
	@Given("user click on contact us link")
	public void user_click_on_contact_us_link() {
	    contactUsPage.clickOnContactUsLink();
	}

	@Then("verify contact us page should be opened")
	public void verify_contact_us_page_should_be_opened() {
	    contactUsPage.verifyContactUsPage();
	}
	
	@Then("fill contact us page with enquiry {string}")
	public void fill_contact_us_page_with_enquiry(String enquiryText) {
	    contactUsPage.fillEnquiry(enquiryText);
	}

	@Then("submit the contact us form")
	public void submit_the_contact_us_form() {
		contactUsPage.submitContactUsForm();
	}
}
