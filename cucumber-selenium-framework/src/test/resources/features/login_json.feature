Feature: Login using JSON

  Scenario Outline: Login using json data
    Given user is on login page
    When user logs in using "<dataKey>" from json
    Then login should be successful
    Examples:
      | dataKey    |
      | validLogin |
      | invalidLogin |

