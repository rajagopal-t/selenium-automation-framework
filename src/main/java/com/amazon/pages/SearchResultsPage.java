package com.amazon.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

/**
 * SearchResultsPage - Page Object for Amazon Search Results.
 * After searching a product, this page shows the results.
 */
public class SearchResultsPage extends BasePage {

    @FindBy(css = "[data-component-type='s-search-result']")
    private List<WebElement> searchResults;

    @FindBy(css = "span.a-color-state")
    private WebElement searchKeywordLabel;

    @FindBy(css = "[data-component-type='s-search-result'] h2 a")
    private List<WebElement> productLinks;

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    // Check if results are displayed
    public boolean areResultsDisplayed() {
        return searchResults.size() > 0;
    }

    // Get count of results on page
    public int getResultCount() {
        return searchResults.size();
    }

    // Click on first product in results
    public ProductPage clickFirstProduct() {
        click(productLinks.get(0));
        return new ProductPage(driver);
    }

    // Get the search keyword shown on results page
    public String getSearchedKeyword() {
        return getText(searchKeywordLabel);
    }
}
