package com.amazon.tests;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * CucumberRunner - Connects Cucumber feature files with TestNG.
 * This class tells TestNG where to find features and step definitions.
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.amazon.stepdef",
        plugin = {"pretty", "html:target/cucumber-report.html"}
)
public class CucumberRunner extends AbstractTestNGCucumberTests {
}
