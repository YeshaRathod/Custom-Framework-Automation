package steps_definations;

import com.framework.WebBased;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;

public class Steps_Background {
	
	WebBased webBase = new WebBased();
	
	@Given("user open {string} browser and enter URL {string}")
	public void user_open_browser_and_enter_url(String browser, String URL) {
	    webBase.createDriver(browser);
	    webBase.enterURL(URL);
	}
	
	@After
	public void closeBwoser() {
		webBase.closeBroswer();
	}
}

//HW
//Login feature file - perform login like enter username password

//About us pageand file and verify about us page

