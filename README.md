# Amazon Selenium Automation Framework

Automation framework for testing Amazon.in using Selenium WebDriver with Java.

## Tech Stack
- Java 11
- Selenium WebDriver 4
- TestNG (test runner)
- Cucumber BDD (for behavior-driven scenarios)
- Maven (build tool)
- Page Object Model (design pattern)

## Project Structure
```
src/
├── main/java/com/amazon/
│   ├── pages/          → Page Object classes (HomePage, SearchResultsPage, etc.)
│   └── utils/          → Utility classes (DriverManager)
└── test/
    ├── java/com/amazon/
    │   ├── tests/      → TestNG test classes
    │   └── stepdef/    → Cucumber step definitions
    └── resources/
        └── features/   → Cucumber .feature files
```

## How to Run

### Run all tests:
```
mvn test
```

### Run specific test class:
```
mvn test -Dtest=SearchTest
```

### Run Cucumber tests only:
```
mvn test -Dtest=CucumberRunner
```

## Key Concepts Used

1. **Page Object Model (POM)** - Each web page has its own Java class with elements and actions
2. **BasePage** - Parent class with reusable methods (click, type, wait)
3. **TestNG** - Manages test execution, assertions, before/after hooks
4. **Cucumber BDD** - Write tests in plain English (Given/When/Then)
5. **DriverManager** - Handles browser setup and teardown using ThreadLocal for parallel safety

## Test Scenarios Covered
- Home page loads correctly
- Amazon logo is visible
- Product search works
- Search results are displayed
- Navigate to product detail page
