package com.po;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.framework.AssertUtils;
import com.framework.SeleniumActions;

public class SearchFunctionPage extends SeleniumActions {

	AssertUtils assertUtils = new AssertUtils();
	
	public SearchFunctionPage() {
		PageFactory.initElements(getDriver(), this);
	}
	
	@FindBy(name = "search")
	private WebElement searchBar;
	
	@FindBy(css = "button[class='btn btn-default btn-lg']")
	private WebElement searchButton;
	
	@FindBy(css = ".product-layout")
	private List<WebElement> productList;
	
	@FindBy(tagName = "h4")
	private WebElement productTagName;
	
	public void clickOnSearchBar() {
		clickOnElement(searchBar);
	}
	
	public void enterProductName(String productName) {
		enterTextInTextbox(searchBar, productName);
	}
	
	public void clickOnSearchButton() {
		clickOnElement(searchButton);
	}
	
	public void validateSearchResult(String keyword) {
		  Assert.assertTrue("No products displayed", productList.size() > 0);

		    for (WebElement product : productList) {
		        String productName = product.findElement(By.tagName("h4")).getText().toLowerCase();
		        Assert.assertTrue("Product name does not match keyword: " + keyword,
		                productName.contains(keyword.toLowerCase()));
		    }
		    System.out.println(productList.size());
	}
	
}
