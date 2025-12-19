package steps_definations;

import com.po.AboutUs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class Steps_AboutUs {
	
	AboutUs aboutUs = new AboutUs();
	
	@Given("user click on about us link")
	public void user_click_on_about_us_link() {
	   aboutUs.clickOnAboutUSLink();
	}

	@Then("verify about us page should be opened")
	public void verify_about_us_page_should_be_opened() {
	   aboutUs.verifyAboutUsPage();
	}

}
