package com.amazon.stepdef;

import com.amazon.pages.HomePage;
import com.amazon.pages.SearchResultsPage;
import com.amazon.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

/**
 * SearchSteps - Step definitions for search.feature file.
 * Each step in the feature file maps to a method here.
 */
public class SearchSteps {

    WebDriver driver;
    HomePage homePage;
    SearchResultsPage resultsPage;

    @Given("I open Amazon website")
    public void openAmazon() {
        driver = DriverManager.getDriver();
        homePage = new HomePage(driver);
        homePage.openAmazon();
    }

    @When("I search for {string}")
    public void searchForProduct(String product) {
        resultsPage = homePage.searchProduct(product);
    }

    @Then("I should see search results")
    public void verifySearchResults() {
        Assert.assertTrue(resultsPage.areResultsDisplayed());
    }

    @Then("I should see the Amazon logo")
    public void verifyLogo() {
        Assert.assertTrue(homePage.isLogoDisplayed());
    }

    @After
    public void closeBrowser() {
        DriverManager.quitDriver();
    }
}
