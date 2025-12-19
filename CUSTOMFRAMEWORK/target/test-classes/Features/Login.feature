Feature: Login

  @smoke
  Scenario:
Verify that login page should be opened

    Given user open "chrome" browser and enter URL "https://tutorialsninja.com/demo/"
    When user click on my account link
    And user click on login link
    Then verify that login page should be opened
    When user enter email "<email>"
    And user enter password "<password>"
    And user click on login button
    Then verify that user is logged in successfully
    And user click on my account dropdown
    Then user click on logout button
    Then verify user is logged out successfully

    Examples:
      | email                    | password   |
      | yesharathod146@gmail.com | yesha@123  |
      | test@gmail.com           | test@123   |
      | verify@yahoo.com         | test@123   |
      | test@gmail.com           | verify@123 |
      | verify123@gmail.com      | verify@123 |
      |                          |            |
