@shazam @api
Feature: Shazam API REST

  Scenario: GET song details
    Given User has Shazam API credentials
    When User requests song details for "1217912247"
    Then response status is 200
    And response contains track title

  Scenario: POST detect song
    Given User has Shazam API credentials
    When User detects song "Let it be"
    Then response status is 204
