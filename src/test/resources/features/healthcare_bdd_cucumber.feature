Feature: Healthcare Website UI Automation

  Background:
    Given I launch the West Florida AHEC website

  Scenario: Search functionality verification
    When I enter "AEHC" into the search bar
    And I submit the search
    Then I should be navigated back to the main menu

  Scenario: Validate navigation through health programs
    When I navigate through the Programs and Tobacco menus
    Then All program links should be accessible

  Scenario: Check services page links
    When I explore the various service links
    Then All service pages should be reachable

  Scenario: Register a new user
    When I go to the registration page
    And I enter valid registration details
    Then The user should be prompted to complete CAPTCHA
