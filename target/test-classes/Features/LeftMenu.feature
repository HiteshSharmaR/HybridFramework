Feature: Click on all left menu option

  @Smoke
  Scenario: Verify that all left menu is working properly
    Given I navigate to the homepage "https://testing.qaautomationlabs.com"
    When I click on all available menus options
    Then All page should be opened properly
