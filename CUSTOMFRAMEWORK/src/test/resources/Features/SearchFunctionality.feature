Feature: Search Functionality

  # Positive Tests
  Scenario:
  Search product

    Given user open "chrome" browser and enter URL "https://tutorialsninja.com/demo/"
    When click on search textbox and enter valid product name "<product_name>"
    And user click on search button
    Then user should able to see search results related to "<product_name>"

Examples:
|product_name|
|iphone|
|IP|
|ip|
| |
|mac|
