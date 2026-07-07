package com.amazon.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * HomePage - Page Object for Amazon Home Page.
 * Contains all elements and actions for the home page.
 */
public class HomePage extends BasePage {

    // --- Page Elements ---

    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchBox;

    @FindBy(id = "nav-search-submit-button")
    private WebElement searchButton;

    @FindBy(id = "nav-link-accountList")
    private WebElement signInLink;

    @FindBy(id = "nav-cart")
    private WebElement cartIcon;

    @FindBy(id = "nav-logo-sprites")
    private WebElement amazonLogo;

    // --- Page Actions ---

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void openAmazon() {
        driver.get("https://www.amazon.in");
    }

    public SearchResultsPage searchProduct(String productName) {
        type(searchBox, productName);
        click(searchButton);
        return new SearchResultsPage(driver);
    }

    public LoginPage clickSignIn() {
        click(signInLink);
        return new LoginPage(driver);
    }

    public boolean isLogoDisplayed() {
        return isDisplayed(amazonLogo);
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
