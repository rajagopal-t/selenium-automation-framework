package com.amazon.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * ProductPage - Page Object for Amazon Product Detail Page.
 */
public class ProductPage extends BasePage {

    @FindBy(id = "productTitle")
    private WebElement productTitle;

    @FindBy(id = "add-to-cart-button")
    private WebElement addToCartButton;

    @FindBy(css = "span.a-price-whole")
    private WebElement productPrice;

    @FindBy(id = "buy-now-button")
    private WebElement buyNowButton;

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String getProductTitle() {
        return getText(productTitle);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public void addToCart() {
        click(addToCartButton);
    }

    public boolean isAddToCartDisplayed() {
        return isDisplayed(addToCartButton);
    }
}
