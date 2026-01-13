Feature: Login feature

  Scenario: Verify login with credentials
    Given user is on login page
    When user enters username "Logesh"
    Then login should be successful
