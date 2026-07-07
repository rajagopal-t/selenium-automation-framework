package com.amazon.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

/**
 * DriverManager - Creates and manages the browser instance.
 * Uses ThreadLocal so each test thread gets its own browser (for parallel execution).
 */
public class DriverManager {

    // ThreadLocal ensures each thread gets its own driver (safe for parallel runs)
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    // Open browser
    public static WebDriver getDriver() {
        if (driver.get() == null) {
            WebDriverManager.chromedriver().setup();
            driver.set(new ChromeDriver());
            driver.get().manage().window().maximize();
        }
        return driver.get();
    }

    // Close browser
    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
