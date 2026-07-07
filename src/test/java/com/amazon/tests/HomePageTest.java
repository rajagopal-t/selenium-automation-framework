package com.amazon.tests;

import com.amazon.pages.HomePage;
import com.amazon.utils.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * HomePageTest - Tests for Amazon Home Page.
 */
public class HomePageTest {

    WebDriver driver;
    HomePage homePage;

    @BeforeMethod
    public void setup() {
        driver = DriverManager.getDriver();
        homePage = new HomePage(driver);
        homePage.openAmazon();
    }

    @Test
    public void testHomePageTitle() {
        String title = homePage.getPageTitle();
        Assert.assertTrue(title.contains("Amazon"), "Title should contain Amazon");
    }

    @Test
    public void testLogoIsDisplayed() {
        Assert.assertTrue(homePage.isLogoDisplayed(), "Amazon logo should be visible");
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
