Feature: Amazon Product Search
  As a customer
  I want to search for products on Amazon
  So that I can find what I want to buy

  Scenario: Search for a product
    Given I open Amazon website
    When I search for "iPhone 15"
    Then I should see search results

  Scenario: Search for electronics
    Given I open Amazon website
    When I search for "Bluetooth headphones"
    Then I should see search results

  Scenario: Verify home page loads
    Given I open Amazon website
    Then I should see the Amazon logo
