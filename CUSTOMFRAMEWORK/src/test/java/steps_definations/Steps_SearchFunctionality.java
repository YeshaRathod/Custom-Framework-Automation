package steps_definations;

import com.po.SearchFunctionPage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Steps_SearchFunctionality {
	
	SearchFunctionPage searchFunctionPage = new SearchFunctionPage();

	@When("click on search textbox and enter valid product name {string}")
	public void click_on_search_textbox_and_enter_valid_product_name(String productName) {
		searchFunctionPage.clickOnSearchBar();
		searchFunctionPage.enterProductName(productName);
	}

	@When("user click on search button")
	public void user_click_on_search_button() {
		searchFunctionPage.clickOnSearchButton();
	}

	@Then("user should able to see search results related to {string}")
	public void user_should_able_to_see_search_results_related_to(String product) {
		searchFunctionPage.validateSearchResult(product);
	}

}
