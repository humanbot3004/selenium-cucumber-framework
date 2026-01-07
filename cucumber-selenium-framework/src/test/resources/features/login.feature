Feature: Login Feature

  Scenario: Valid Login
    Given user is on login page
    When user logs in with username "tomsmith" and password "SuperSecretPassword!"
    Then login should be successful
