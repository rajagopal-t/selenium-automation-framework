package com.amazon.tests;

import com.amazon.pages.HomePage;
import com.amazon.pages.SearchResultsPage;
import com.amazon.utils.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * SearchTest - Tests for Amazon product search functionality.
 */
public class SearchTest {

    WebDriver driver;
    HomePage homePage;

    @BeforeMethod
    public void setup() {
        driver = DriverManager.getDriver();
        homePage = new HomePage(driver);
        homePage.openAmazon();
    }

    @Test
    public void testSearchProduct() {
        SearchResultsPage resultsPage = homePage.searchProduct("iPhone 15");
        Assert.assertTrue(resultsPage.areResultsDisplayed(), "Search results should be displayed");
    }

    @Test
    public void testSearchResultsCount() {
        SearchResultsPage resultsPage = homePage.searchProduct("Samsung Galaxy");
        Assert.assertTrue(resultsPage.getResultCount() > 0, "Should have at least 1 result");
    }

    @Test
    public void testSearchWithDifferentProducts() {
        SearchResultsPage resultsPage = homePage.searchProduct("laptop");
        Assert.assertTrue(resultsPage.areResultsDisplayed(), "Laptop results should appear");
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
