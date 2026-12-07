
Feature: Non-Fiction book filtering
  As a bookstore customer
  I want to filter Non-Fiction books
  So that I can find books matching my preferences

  Background:
    Given the Online Bookstore application is running
    And the customer opens the books page

  Scenario: Display all four Non-Fiction filter groups
    When the customer selects the Non-Fiction category
    Then the Format filter should be displayed
    And the Language filter should be displayed
    And the Publication Date filter should be displayed
    And the Customer Rating filter should be displayed

  Scenario: Filter Non-Fiction books by format
    Given the customer selects the Non-Fiction category
    When the customer selects Paperback format
    Then only Paperback Non-Fiction books should be displayed

  Scenario: Filter Non-Fiction books by language
    Given the customer selects the Non-Fiction category
    When the customer selects English language
    Then only English Non-Fiction books should be displayed

  Scenario: Filter Non-Fiction books by publication date
    Given the customer selects the Non-Fiction category
    When the customer selects Last 30 days
    Then only Non-Fiction books published within the last 30 days should be displayed

  Scenario: Filter Non-Fiction books by customer rating
    Given the customer selects the Non-Fiction category
    When the customer selects 4 stars and above
    Then only Non-Fiction books rated 4 stars or higher should be displayed

  Scenario: Apply multiple Non-Fiction filters using AND logic
    Given the customer selects the Non-Fiction category
    When the customer selects Paperback format
    And the customer selects English language
    Then only books matching both selected filters should be displayed

  Scenario: Clear selected Non-Fiction filters
    Given the customer has selected Non-Fiction filters
    When the customer clicks Clear
    Then all selected filters should be reset

  Scenario: Preserve existing Fiction filtering
    Given the customer selects the Fiction category
    When the customer selects Ebook format
    Then only matching Fiction books should be displayed
    And Non-Fiction filter controls should not be displayed

  Scenario: Preserve All Categories behavior
    Given the customer selects All Categories
    When the customer applies a Fiction filter
    Then Fiction books should follow the existing filtering behavior
    And Non-Fiction books should remain unfiltered
